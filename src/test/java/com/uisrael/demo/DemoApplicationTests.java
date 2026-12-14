package com.uisrael.demo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.demo.infraestructura.persistencia.jpa.*;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
		leerEntidades();
	}

	public String leerEntidades() {
	
		RolesEntity nuevoRol = new RolesEntity();
		nuevoRol.setIdRol(1);
		nuevoRol.setNombreRol("Barista");
		nuevoRol.setDescripcion("Encargado de preparación de café");

		CategoriaEntity nuevaCategoria = new CategoriaEntity();
		nuevaCategoria.setIdCategoria(1);
		nuevaCategoria.setNombreCategoria("Bebidas Calientes");
		nuevaCategoria.setDescripcion("Cafés, tés e infusiones");

		ClienteEntity nuevoCliente = new ClienteEntity();
		nuevoCliente.setIdCliente(1);
		nuevoCliente.setCedulaRuc("1712345678");
		nuevoCliente.setNombreCompleto("Mario Pérez");
		nuevoCliente.setCorreo("mperez@uisrael.edu.ec");
		nuevoCliente.setTelefono("0991234567");
		nuevoCliente.setPuntosAcumulados(10);

		MesaEntity nuevaMesa = new MesaEntity();
		nuevaMesa.setIdMesa(1);
		nuevaMesa.setNumeroMesa(5);
		nuevaMesa.setCapacidad(4);
		nuevaMesa.setEstado("Disponible");

		EmpleadoEntity nuevoEmpleado = new EmpleadoEntity();
		nuevoEmpleado.setIdEmpleado(1);
		nuevoEmpleado.setIdRol(1);
		nuevoEmpleado.setNombres("Carlos");
		nuevoEmpleado.setApellidos("Gómez");
		nuevoEmpleado.setCedula("1798765432");
		nuevoEmpleado.setTelefono("0987654321");
		nuevoEmpleado.setEstado(true);

		ProductoEntity nuevoProducto = new ProductoEntity();
		nuevoProducto.setIdProducto(1);
		nuevoProducto.setIdCategoria(1);
		nuevoProducto.setNombre("Capuchino");
		nuevoProducto.setPrecioUnitario(new BigDecimal("2.50"));
		nuevoProducto.setDisponible(true);

		IngredienteEntity nuevoIngrediente = new IngredienteEntity();
		nuevoIngrediente.setIdIngrediente(1);
		nuevoIngrediente.setIdProducto(1);
		nuevoIngrediente.setNombreInsumo("Café en grano");
		nuevoIngrediente.setCantidadRequerida(new BigDecimal("18.00"));
		nuevoIngrediente.setStockActual(new BigDecimal("500.00"));
		nuevoIngrediente.setUnidadMedida("gramos");

		PedidoEntity nuevoPedido = new PedidoEntity();
		nuevoPedido.setIdPedido(1);
		nuevoPedido.setIdMesa(1);
		nuevoPedido.setIdEmpleado(1);
		nuevoPedido.setFechaHora(LocalDateTime.now());
		nuevoPedido.setEstadoPedido("En preparación");

		DetallePedidoEntity nuevoDetalle = new DetallePedidoEntity();
		nuevoDetalle.setIdDetalle(1);
		nuevoDetalle.setIdPedido(1);
		nuevoDetalle.setIdProducto(1);
		nuevoDetalle.setCantidad(2);
		nuevoDetalle.setSubtotal(new BigDecimal("5.00"));
		nuevoDetalle.setNotasCocina("Sin azúcar");

		FacturaEntity nuevaFactura = new FacturaEntity();
		nuevaFactura.setIdFactura(1);
		nuevaFactura.setIdPedido(1);
		nuevaFactura.setIdCliente(1);
		nuevaFactura.setFechaEmision(LocalDateTime.now());
		nuevaFactura.setSubtotal(new BigDecimal("5.00"));
		nuevaFactura.setImpuesto(new BigDecimal("0.75"));
		nuevaFactura.setTotal(new BigDecimal("5.75"));
		nuevaFactura.setMetodoPago("Efectivo");

		return null;
	}
}