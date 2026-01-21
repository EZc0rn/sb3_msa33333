package com.example.gatewayservice.service;

import com.example.gatewayservice.dto.LoginRequest;
import com.example.gatewayservice.dto.LoginResponse;
import com.example.gatewayservice.dto.RegisterRequest;
import com.example.gatewayservice.entity.User;
import com.example.gatewayservice.repository.UserRepository;
import com.example.gatewayservice.util.JwtUtil;
import com.example.gatewayservice.util.Sha512Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;


    public Mono<LoginResponse> login(LoginRequest request) {
        return Mono.fromCallable(() ->
                userRepository.findBySellComId(request.getSellComId())
                        .orElseThrow(() -> new RuntimeException("User not found"))
        ).map(user -> {
            String hashed = Sha512Util.hash(
                    request.getSellComPw(),
                    user.getSalt()
            );

            if (!hashed.equals(user.getSellComPw())) {
                throw new RuntimeException("Invalid password");
            }

            String token = jwtUtil.generateToken(user.getSellComId());
            return new LoginResponse(token, user.getSellComId(), user.getRole());
        });
    }

    public Mono<Void> register(RegisterRequest request) {
        return Mono.fromRunnable(() -> {
            if (userRepository.findBySellComId(request.getSellComId()).isPresent()) {
                throw new RuntimeException("Duplicate user");
            }

            String salt = Sha512Util.generateSalt();
            String hashed = Sha512Util.hash(request.getSellComPw(), salt);

            User user = new User();
            user.setSellComName(request.getSellComName());
            user.setSellRegNum(request.getSellRegNum());
            user.setSellRepName(request.getSellRepName());
            user.setSellComAdr(request.getSellComAdr());
            user.setSellComNum(request.getSellComNum());
            user.setSellBmName(request.getSellBmName());
            user.setSellBmNum(request.getSellBmNum());
            user.setSellBmDep(request.getSellBmDep());
            user.setSellComId(request.getSellComId());
            user.setSellComPw(hashed);
            user.setSalt(salt);
            user.setSellComEmail(request.getSellComEmail());
            user.setRole("USER");

            userRepository.save(user);
        });
    }
}
