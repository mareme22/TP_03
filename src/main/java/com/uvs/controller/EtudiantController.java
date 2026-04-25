package com.uvs.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uvs.entity.Etudiant;
import com.uvs.repository.EtudiantRepository;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

   // 🔹 GET ALL
    @GetMapping
    public List<Etudiant> getAll() {
        return repository.findAll();
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // 🔹 CREATE
    @PostMapping
    public Etudiant save(@RequestBody Etudiant etudiant) {
        return repository.save(etudiant);
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e) {
        e.setId(id);
        return repository.save(e);
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // 🔹 SEARCH
    @GetMapping("/search")
    public List<Etudiant> search(@RequestParam String nom) {
        return repository.findByNomStartsWith(nom);
    }
}
