package br.com.senai.backend.projeto_comercio.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.senai.backend.projeto_comercio.models.Usuario;
import br.com.senai.backend.projeto_comercio.repositories.UsuarioRepository;

    
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/cadastrar")
    public Usuario cadastrar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

   
}

