package com.acesso.apiserver.controller;


import com.acesso.apiserver.model.User;
import com.acesso.apiserver.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class ControllerFake {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<User>>  retornaListaUsuarios(){
        List<User> retorno = userService.listaUsuarios();
        return ResponseEntity.ok(retorno);
    }

}
