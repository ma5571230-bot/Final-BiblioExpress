package com.biblioexpress.dto;

public record DevolucionResponse(String codigoMaterial, int socioId, int diasAtraso, double multaTotal, String mensaje) {}