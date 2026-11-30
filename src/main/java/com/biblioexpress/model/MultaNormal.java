package com.biblioexpress.model;

import org.springframework.stereotype.Component;

@Component("normal")
public class MultaNormal implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return Math.max(0, diasAtraso) * 100.0;
    }
}