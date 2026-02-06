package com.david.CadastroDeUsuarios.controller;


import com.david.CadastroDeUsuarios.model.UsuarioModel;
import com.david.CadastroDeUsuarios.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public UsuarioModel criarUsuario(@RequestBody UsuarioModel usuarioModel) {
        return usuarioService.criarUsuario(usuarioModel);
    }

    @GetMapping
    public List<UsuarioModel> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @DeleteMapping("/{id}")
    public void deletarUsuario(@PathVariable Long id) {
        usuarioService.deletarUsuario(id);
    }

}
