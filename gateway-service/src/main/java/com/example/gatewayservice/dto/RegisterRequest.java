package com.example.gatewayservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String sellComName;
    private String sellRegNum;
    private String sellRepName;
    private String sellComAdr;
    private String sellComNum;
    private String sellBmName;
    private String sellBmNum;
    private String sellBmDep;
    private String SellComId;
    private String salt;
    private String SellComPw;
    private String sellComEmail;
} 