package com.nam.orders_project.application.domain.model;

public record Address(String country, String city, String postalCode, String addressLine) {

    public Address{
        if(country() == null || country().isBlank()){
            throw new IllegalArgumentException("El pais es obligatorio");
        }

        if(city() == null || city().isBlank()){
            throw new IllegalArgumentException("La ciudad es obligatorio");
        }

        if(postalCode() == null || postalCode().isBlank()){
            throw new IllegalArgumentException("El codigo postal es obligatorio");
        }

        if(addressLine() == null || addressLine().isBlank()){
            throw new IllegalArgumentException("La direccion es obligatorio");
        }
    }

}
