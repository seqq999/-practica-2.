package cr.ac.ucr.paraiso.ie.C36342.practica2.controller;

import cr.ac.ucr.paraiso.ie.C36342.practica2.domain.Asignacion;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/asignaciones")
@CrossOrigin(origins = "*") // Habilitar peticiones desde cualquier origen para desarrollo.
public class AsignacionController {

    private final List<Asignacion> asignaciones = new ArrayList<>();
    private int autoincrementId = 1;

    public AsignacionController() {
        // Datos semilla iniciales.
        asignaciones.add(new Asignacion(
                autoincrementId++,
                "Práctica Guiada 1",
                "Completar el servidor Java nativo",
                "2026-08-25",
                true
        ));

        asignaciones.add(new Asignacion(
                autoincrementId++,
                "Laboratorio 1",
                "Implementar la persistencia con Maven",
                "2026-08-30",
                false
        ));
    }

    @GetMapping
    public List<Asignacion> obtenerTodas() {
        System.out.println("[API GET] Listado solicitado...");
        return asignaciones;
    }

    @PostMapping
    public ResponseEntity<?> agregarAsignacion(@RequestBody Asignacion nueva) {
        System.out.println("[API POST] Recibiendo: " + nueva.getTitulo());

        // ERROR INTENCIONAL PARA EL TALLER DE DEPURACION:
        // Si el titulo es nulo/vacio, simulamos un NullPointerException.
        if (nueva.getTitulo() == null || nueva.getTitulo().trim().isEmpty()) {
            throw new NullPointerException("El titulo no puede procesarse porque es nulo o vacio.");
        }

        // Si la descripcion esta vacia, retornamos BAD_REQUEST.
        if (nueva.getDescripcion() == null || nueva.getDescripcion().trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("La descripcion es obligatoria.");
        }

        nueva.setId(autoincrementId++);
        asignaciones.add(nueva);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }
}
