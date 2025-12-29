package org.sid.keycloackrolesapp.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class DemoController {
    @GetMapping("/msg")
    @PreAuthorize("hasAnyAuthority('USER')")
    public String getMessage(){
        return "bien venu dans le monde de la sécurité avancée !";
    }
    @GetMapping("/info")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public String getInfo(){
        return "Bien venu à l’authentification via Keycloak";
    }
}