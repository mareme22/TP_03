package com.uvs;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.uvs.entity.Etudiant;
import com.uvs.repository.EtudiantRepository;

@SpringBootApplication
public class Tp3InstallationDeSpringBootApplication implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    public static void main(String[] args) {
        SpringApplication.run(Tp3InstallationDeSpringBootApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        etudiantRepository.save(new Etudiant(null, "Diop", "Moussa", new Date()));
        etudiantRepository.save(new Etudiant(null, "Diallo", "Awa", new Date()));
        etudiantRepository.save(new Etudiant(null, "Fall", "Ibrahima", new Date()));

        System.out.println("Étudiants ajoutés !");
    }
}