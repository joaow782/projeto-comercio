package br.com.senai.backend.projeto_comercio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.backend.projeto_comercio.controllers.UsuarioService;
import br.com.senai.backend.projeto_comercio.models.Usuario;




@RestController
@RequestMapping("/Usuario")
public class UsuarioController {

   @Autowired 
   private UsuarioService usuarioService;

    @PostMapping("/cadastrar")
    public Usuario cadastrar(@RequestBody Usuario usuario){   
        return usuarioService.cadastrar(usuario);
    }
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String senha) {
        boolean logou = usuarioService.login(email, senha);
        if (logou){
            return "Login efetuado.";
        }
            return "Credencias inválidas";
    }
    

    }
