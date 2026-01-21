package com.example.gatewayservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sellComName;

    @Column(nullable = false)
    private String sellRegNum;

    @Column(nullable = false)
    private String sellRepName;

    @Column(nullable = false)
    private String sellComAdr;

    @Column(nullable = false)
    private String sellComNum;

    @Column(nullable = false)
    private String sellBmName;

    @Column(nullable = false)
    private String sellBmNum;

    @Column(nullable = false)
    private String sellBmDep;

    @Column(unique = true, nullable = false)
    private String sellComId; //UserName을 대체

    @Column(nullable = false, length = 32)
    private String salt;

    @Column(nullable = false)
    private String sellComPw; // password를 대체

    @Column(nullable = false)
    private String sellComEmail; // Email을 대체

//    @Column(nullable = false, length = 1)
//    private String approv_yn = "N";

    private String role = "USER";
} 