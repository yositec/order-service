package com.yositec.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "orders")
@RegisterForReflection
public class Order extends PanacheEntity {
    @NotBlank(message = "El nombre del cliente no puede estar vacío")
    public String customerName;

    @NotBlank(message = "El producto no puede estar vacío")
    public String product;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    public BigDecimal price;

    public String status;
}