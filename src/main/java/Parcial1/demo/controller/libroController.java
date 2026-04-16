package Parcial1.demo.controller;

import Parcial1.demo.model.libro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class libroController {

    private final List<libro> listaLibros = new ArrayList<>(Arrays.asList(
        new libro(1L, "Cien años de soledad", "Gabriel García Márquez", "123", 1967, "Realismo mágico"),
        new libro(2L, "1984", "George Orwell", "456", 1949, "Distopía"),
        new libro(3L, "El principito", "Antoine de Saint-Exupéry", "789", 1943, "Fábula"),
        new libro(4L, "Don Quijote", "Miguel de Cervantes", "321", 1605, "Novela"),
        new libro(5L, "It", "Stephen King", "654", 1986, "Terror")
    ));

    private Long siguienteId = 6L;

    @GetMapping("/libros")
    public ResponseEntity<List<libro>> obtenerLibros(
            @RequestParam(name = "anio", required = false) Integer anio,
            @RequestParam(name = "genero", required = false) String genero,
            @RequestParam(name = "titulo", required = false) String titulo
    ) {

        List<libro> resultado = listaLibros.stream()
                .filter(l -> (anio == null || l.getAnio() == anio))
                .filter(l -> (genero == null || l.getGenero().equalsIgnoreCase(genero)))
                .filter(l -> (titulo == null || l.getTitulo().toLowerCase().contains(titulo.toLowerCase())))
                .collect(Collectors.toList());

        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/libros/{id}")
    public ResponseEntity<?> obtenerLibroPorId(@PathVariable("id") Long id) {

        Optional<libro> libro = listaLibros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst();

        return libro.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/libros")
    public ResponseEntity<libro> crearLibro(@RequestBody libro libro) {
        libro.setId(siguienteId++);
        listaLibros.add(libro);
        return ResponseEntity.ok(libro);
    }

    @PutMapping("/libros/{id}")
    public ResponseEntity<?> actualizarLibro(@PathVariable Long id, @RequestBody libro libroActualizado) {

        for (libro l : listaLibros) {
            if (l.getId().equals(id)) {
                l.setId(id);
                return ResponseEntity.ok(l);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/libros/{id}")
    public ResponseEntity<?> eliminarLibro(@PathVariable Long id) {

        boolean eliminado = listaLibros.removeIf(l -> l.getId().equals(id));

        if (eliminado) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}