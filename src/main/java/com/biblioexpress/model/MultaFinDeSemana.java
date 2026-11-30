package com.biblioexpress.model;

import org.springframework.stereotype.Component;

@Component("findesemana")
public class MultaFinDeSemana implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso > 0 ? 200.0 : 0.0;
    }
}