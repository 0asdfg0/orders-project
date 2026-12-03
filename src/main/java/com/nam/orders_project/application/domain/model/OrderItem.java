package com.nam.orders_project.application.domain.model;

import java.util.Objects;
import java.util.UUID;

public record OrderItem(UUID productId, String productName, Money unitPrice, int quantity) {

  public OrderItem {
    Objects.requireNonNull(productId, "El producto es obligatorio");
    Objects.requireNonNull(unitPrice, "El precio es obligatorio");

    if (productName == null || productName.isBlank()) {
      throw new IllegalArgumentException("El nombre del producto es obligatorio");
    }

    if (quantity <= 0) {
      throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
    }
  }

  public Money subtotal() {
    return unitPrice.multiply(quantity);
  }
}
