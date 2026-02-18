package com.alura.forohub.controller;

import com.alura.forohub.domain.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrarTopico(@RequestBody @Valid DatosRegistroTopico datosRegistro) {
        if (topicoRepository.existsByTituloAndMensaje(datosRegistro.titulo(), datosRegistro.mensaje())) {
            return ResponseEntity.badRequest().body("Error: Ya existe un tópico con el mismo título y mensaje.");
        }
        Topico topico = new Topico(datosRegistro.titulo(), datosRegistro.mensaje(), datosRegistro.autor(), datosRegistro.curso());
        topicoRepository.save(topico);
        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosRespuestaTopico>> listarTopicos(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable paginacion) {
        return ResponseEntity.ok(topicoRepository.findAll(paginacion).map(DatosRespuestaTopico::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaTopico> detallarTopico(@PathVariable Long id) {
        Optional<Topico> topicoOpcional = topicoRepository.findById(id);
        if (topicoOpcional.isPresent()) {
            return ResponseEntity.ok(new DatosRespuestaTopico(topicoOpcional.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizarTopico(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datosActualizar) {
        Optional<Topico> topicoOpcional = topicoRepository.findById(id);
        if (topicoOpcional.isPresent()) {
            if (topicoRepository.existsByTituloAndMensajeAndIdNot(datosActualizar.titulo(), datosActualizar.mensaje(), id)) {
                return ResponseEntity.badRequest().body("Error: Ya existe otro tópico con el mismo título y mensaje.");
            }
            Topico topico = topicoOpcional.get();
            topico.actualizarDatos(datosActualizar);
            return ResponseEntity.ok(new DatosRespuestaTopico(topico));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        Optional<Topico> topicoOpcional = topicoRepository.findById(id);
        if (topicoOpcional.isPresent()) {
            topicoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
