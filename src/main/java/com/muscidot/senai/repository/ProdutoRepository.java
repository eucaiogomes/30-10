package com.muscidot.senai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.muscidot.senai.models.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    
} 