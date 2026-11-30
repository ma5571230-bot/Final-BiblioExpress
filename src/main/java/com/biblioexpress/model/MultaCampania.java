package com.biblioexpress.model;

import org.springframework.stereotype.Component;

@Component("campania")
public class MultaCampania implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return Math.max(0, diasAtraso) * 60.0;
    }
}