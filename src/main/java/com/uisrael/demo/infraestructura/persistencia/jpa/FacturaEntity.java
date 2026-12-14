package com.uisrael.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "facturas")
public class FacturaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idFactura;
	private int idPedido;
	private int idCliente;
	private LocalDateTime fechaEmision;
	private BigDecimal subtotal;
	private BigDecimal impuesto;
	private BigDecimal total;
	private String metodoPago;
}