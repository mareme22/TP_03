package com.uvs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.uvs.entity.Etudiant;

@RepositoryRestResource(path = "etudiants")
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findByNomStartsWith(String nom);
}