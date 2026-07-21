package com.example.shorturl.repository;

import com.example.shorturl.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository extends JpaRepository<Link, Long> {

    Link findByCode(String code);
}
