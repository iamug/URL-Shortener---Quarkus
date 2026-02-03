package com.example.url;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "urls", indexes = {@Index(columnList = "code", unique = true)})
public class Url extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 2048)
    public String targetUrl;   // original URL

    @Column(nullable = false, unique = true)
    public String code;        // short code
}
