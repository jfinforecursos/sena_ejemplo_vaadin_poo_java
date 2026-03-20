package com.example.application.views.inicio;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.List;

import org.vaadin.lineawesome.LineAwesomeIconUrl;

@PageTitle("Inicio")
@Route("")
@Menu(order = 0, icon = LineAwesomeIconUrl.FILE)
public class InicioView extends VerticalLayout {

    // 1. Atributos de clase para mantener el estado
    private final List<Empleado> listaEmpleados = new ArrayList<>();
    private final Grid<Empleado> grid = new Grid<>(Empleado.class, false);
    private Empleado empleadoEditando = null; // Rastrea si estamos editando uno existente
   
    public InicioView() {

        // --- TITULO ---
        add(new H2("Panel de Control de Empleados"));

        // --- COMPONENTES DEL FORMULARIO ---
        TextField txtNombre = new TextField("Nombre");
        NumberField numSalario = new NumberField("Salario Base");
        ComboBox<String> cbTipo = new ComboBox<>("Cargo / Rol");
        cbTipo.setItems("Chef", "Mesero");

        NumberField numAdicional = new NumberField("Bono / Propinas");
        numAdicional.setPlaceholder("Ingrese el valor...");

        // Cambiar label dinámicamente según el tipo seleccionado
        cbTipo.addValueChangeListener(event -> {
            String tipo = event.getValue();
            if ("Chef".equals(tipo)) {
                numAdicional.setLabel("Bono Extra");
            } else if ("Mesero".equals(tipo)) {
                numAdicional.setLabel("Propinas");
            } else {
                numAdicional.setLabel("Bono / Propinas");
            }
        });

        Button btnAgregar = new Button("Registrar");
        btnAgregar.addClickListener(event -> {
            if (empleadoEditando == null) {
                crearNuevoEmpleado(txtNombre.getValue(), numSalario.getValue(), cbTipo.getValue(), numAdicional.getValue());
            } else {
                actualizarEmpleado(txtNombre.getValue(), numSalario.getValue(), cbTipo.getValue(), numAdicional.getValue());
            }
            limpiarFormulario(txtNombre, numSalario, cbTipo, numAdicional, btnAgregar);
        });
        btnAgregar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        

        // --- CONFIGURACIÓN DEL GRID ---
        grid.addColumn(Empleado::getNombre).setHeader("Nombre");
        grid.addColumn(Empleado::getSueldoBase).setHeader("Sueldo Base");
        grid.addColumn(e -> e instanceof Chef ? "Chef" : "Mesero").setHeader("Tipo de Empleado");
        grid.addColumn(e -> String.format("%.2f", e.calcularSueldo())).setHeader("Sueldo Total");
        
        // Columna de Acciones (Editar y Eliminar)
        grid.addComponentColumn(emp -> {
            Button btnEdit = new Button("Editar", e -> prepararEdicion(emp, txtNombre, numSalario, cbTipo, numAdicional, btnAgregar));
            Button btnDel = new Button("Eliminar", e -> eliminarEmpleado(emp));
            btnDel.addThemeVariants(ButtonVariant.LUMO_ERROR);
            return new HorizontalLayout(btnEdit, btnDel);
        }).setHeader("Acciones");

        grid.setItems(listaEmpleados);

        // --- LAYOUTS ---
        HorizontalLayout formulario = new HorizontalLayout(txtNombre, numSalario, cbTipo, numAdicional, btnAgregar);
        formulario.setVerticalComponentAlignment(Alignment.END, btnAgregar);

        add(formulario, grid);

    }

    // CREATE: Crear nuevo empleado
    private void crearNuevoEmpleado(String nombre, Double salario, String tipo, Double adicional) {
        if (validarCampos(nombre, salario, tipo, adicional)) {
            Empleado nuevoEmpleado = instanciarEmpleado(nombre, salario, tipo, adicional);
            listaEmpleados.add(nuevoEmpleado);
            grid.getDataProvider().refreshAll();
            Notification.show("Empleado registrado: " + nombre);
        }
    }

    // UPDATE: Guardar cambios en empleado existente
    private void actualizarEmpleado(String nombre, Double salario, String tipo, Double adicional) {
        if (validarCampos(nombre, salario, tipo, adicional) && empleadoEditando != null) {
            int index = listaEmpleados.indexOf(empleadoEditando);
            listaEmpleados.set(index, instanciarEmpleado(nombre, salario, tipo, adicional));
            grid.getDataProvider().refreshAll();
            Notification.show("Empleado actualizado: " + nombre);
        }
    }

    // DELETE: Eliminar empleado
    private void eliminarEmpleado(Empleado e) {
        listaEmpleados.remove(e);
        grid.getDataProvider().refreshAll();
        Notification.show("Empleado eliminado");
    }

    // Acción para cargar datos en el formulario
    private void prepararEdicion(Empleado e, TextField txt, NumberField num, ComboBox<String> cb, NumberField adi, Button btn) {
        empleadoEditando = e;
        txt.setValue(e.getNombre());
        num.setValue(e.getSueldoBase());
        
        if (e instanceof Chef) {
            cb.setValue("Chef");
            adi.setValue(((Chef) e).getBonoCucharaDeOro());
        } else {
            cb.setValue("Mesero");
            adi.setValue(((Mesero) e).getPropinasSemanales());
        }
        
        btn.setText("Guardar Cambios");
    }

    // Herramientas auxiliares
    private boolean validarCampos(String n, Double s, String t, Double a) {
        if (n == null || n.isEmpty() || s == null || s <= 0 || t == null || a == null || a < 0) {
            Notification.show("Datos inválidos. Por favor revise el formulario.");
            return false;
        }
        return true;
    }

    private Empleado instanciarEmpleado(String n, Double s, String t, Double a) {
        return "Chef".equals(t) ? new Chef(n, s, a) : new Mesero(n, s, a);
    }

    private void limpiarFormulario(TextField t, NumberField n, ComboBox<String> c, NumberField a, Button b) {
        t.clear();
        n.clear();
        c.clear();
        a.clear();
        b.setText("Registrar");
        empleadoEditando = null;
    }
}
