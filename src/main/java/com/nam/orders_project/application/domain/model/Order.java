package com.nam.orders_project.application.domain.model;

import lombok.Getter;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
public class Order {

  private final UUID id;
  private final UUID customerId;
  private final List<OrderItem> items;
  private final Address destination;
  private final Money subtotal;
  private final Money shippingCost;
  private final Money total;
  private final Instant createdAt;

  private OrderStatus status;
  private Instant updatedAt;

  public Order(
      UUID customerId,
      List<OrderItem> items,
      Address destination,
      Money shippingCost,
      Instant now) {

    this.customerId = Objects.requireNonNull(customerId, "El cliente es obligatorio");
    this.destination = Objects.requireNonNull(destination, "El destino es obligatorio");
    this.shippingCost = Objects.requireNonNull(shippingCost, "El costo de envio es obligatorio");

    Objects.requireNonNull(items, "Las lineas son obligatorias");
    Objects.requireNonNull(now, "La fecha es obligatoria");

    if (items.isEmpty()) {
      throw new IllegalArgumentException("El pedido debe tener al menos un producto");
    }

    this.items = List.copyOf(items);
    this.subtotal = calculateSubtotal(this.items);
    this.total = subtotal.plus(shippingCost);

    this.id = UUID.randomUUID();
    this.status = OrderStatus.CREATED;
    this.createdAt = now;
    this.updatedAt = now;
  }

  public void confirm(Instant now) {
    Objects.requireNonNull(now, "La fecha es obligatoria");

    if (this.status != OrderStatus.CREATED) {
      throw new IllegalArgumentException("Solo se puede confirmar un pedido en estado CREATED");
    }

    status = OrderStatus.CONFIRMED;
    updatedAt = now;
  }

  public void cancel(Instant now) {
    Objects.requireNonNull(now, "La fecha es obligatoria");

    if (this.status != OrderStatus.CREATED && status != OrderStatus.CONFIRMED) {
      throw new IllegalArgumentException(
          "Solo se puede cancelar un pedido en estado CREATED o CONFIRMED");
    }

    status = OrderStatus.CANCELLED;
    updatedAt = now;
  }

  private static Money calculateSubtotal(List<OrderItem> items) {
    return items.stream()
        .map(OrderItem::subtotal)
        .reduce(Money::add)
        .orElseThrow(
            () -> new IllegalArgumentException("El pedido debe tener al menos un producto"));
  }
}
