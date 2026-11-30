package com.biblioexpress.service;

import com.biblioexpress.dto.*;
import com.biblioexpress.model.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BibliotecaService {

    private final Map<String, Material> materiales = new HashMap<>();
    private final Map<Integer, Socio> socios = new HashMap<>();
    private final Map<String, MultaStrategy> estrategias;

    public BibliotecaService(Map<String, MultaStrategy> estrategias) {
        this.estrategias = estrategias;

        materiales.put("L1", new Libro("L1", "El principito", true, "Robert C. Martin"));
        materiales.put("L2", new Libro("L2", "Harry Potter", true, "Craig Walls"));
        materiales.put("R1", new Revista("R1", "Historieta; Mafalda", true, 204));

        socios.put(1, new SocioRegular(1, "Ana Arias"));
        socios.put(2, new SocioPremium(2, "Lucas Luna"));
    }

    public String prestar(PrestamoRequest req) {
        Socio socio = socios.get(req.socioId());
        Material material = materiales.get(req.codigoMaterial());

        if (socio == null || material == null) {
            throw new IllegalArgumentException("Socio o material inexistente");
        }
        if (!material.isDisponible()) {
            throw new IllegalStateException("El material no esta disponible");
        }

        material.setDisponible(false);
        return "Prestamo registrado para " + socio.getNombre() + " - material: " + material.getCodigo();
    }

    public DevolucionResponse devolver(DevolucionRequest req) {
        Socio socio = socios.get(req.socioId());
        Material material = materiales.get(req.codigoMaterial());

        if (socio == null || material == null) {
            throw new IllegalArgumentException("Socio o material inexistente");
        }

        String clave = req.tipoMulta() == null ? "normal" : req.tipoMulta().toLowerCase();
        MultaStrategy strategy = estrategias.getOrDefault(clave, estrategias.get("normal"));

        double multaBase = strategy.calcular(req.diasAtraso());
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        return new DevolucionResponse(
                material.getCodigo(),
                socio.getId(),
                req.diasAtraso(),
                multaFinal,
                "Devolucion procesada correctamente"
        );
    }

    public List<MaterialResponse> obtenerDisponibles() {
        List<MaterialResponse> disponibles = new ArrayList<>();
        for (Material m : materiales.values()) {
            if (m.isDisponible()) {
                disponibles.add(new MaterialResponse(m.getCodigo(), m.getTitulo(), m.isDisponible()));
            }
        }
        return disponibles;
    }

    public List<String> depurarDnis(List<String> dnis) {
        Set<String> vistos = new HashSet<>();
        List<String> unicos = new ArrayList<>();

        if (dnis == null) return unicos;

        for (String dni : dnis) {
            if (dni != null && vistos.add(dni)) {
                unicos.add(dni);
            }
        }
        return unicos;
    }
}