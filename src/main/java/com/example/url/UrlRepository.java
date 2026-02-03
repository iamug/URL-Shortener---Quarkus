package com.example.url;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UrlRepository implements PanacheRepository<Url> {

    public Optional<Url> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }
}
