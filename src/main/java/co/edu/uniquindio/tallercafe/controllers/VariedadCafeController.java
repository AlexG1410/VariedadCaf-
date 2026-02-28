package co.edu.uniquindio.tallercafe.controllers;

import co.edu.uniquindio.tallercafe.model.VariedadCafe;
import co.edu.uniquindio.tallercafe.services.VariedadCafeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafes")
public class VariedadCafeController {

    private final VariedadCafeService variedadCafeService;

    public VariedadCafeController(VariedadCafeService variedadCafeService) {
        this.variedadCafeService = variedadCafeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VariedadCafe crearCafe(@RequestBody VariedadCafe variedadCafe) {
        return variedadCafeService.guardarVariedad(variedadCafe);
    }

    @GetMapping
    public List<VariedadCafe> obtenerTodos() {
        return variedadCafeService.listarVariedades();
    }
}