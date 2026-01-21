package com.example.gatewayservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    private String SellComId;
    private String sellComPw;
} 