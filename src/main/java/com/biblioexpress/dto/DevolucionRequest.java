package com.biblioexpress.dto;

public record DevolucionRequest(int socioId, String codigoMaterial, int diasAtraso, String tipoMulta) {}