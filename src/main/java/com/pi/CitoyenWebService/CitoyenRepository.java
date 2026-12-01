package com.pi.CitoyenWebService;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitoyenRepository extends JpaRepository<Citoyen,Long> {
    Citoyen findByCin(String cin);
    List <Citoyen> findByPrenom(String prenom);

    List<Citoyen> id(Long id);
}
