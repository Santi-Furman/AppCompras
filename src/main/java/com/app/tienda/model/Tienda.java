package com.app.tienda.model;

public enum Tienda {

    CARLITOS("Carlitos"),
    COLONIAL("Colonial"),
    VETERINARIA("Veterinaria"),
    FROSTY("Frosty"),
    CARNICERIA("Carnicería");

    private final String displayName;

    Tienda(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}