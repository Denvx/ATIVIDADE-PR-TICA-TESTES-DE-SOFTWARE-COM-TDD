package com.example.demo;

public class ValidacaoDados {

    public boolean validarLogin(String usuario, String senha) {
        if (usuario == null || usuario.isEmpty() || senha == null || senha.isEmpty()) {
            return false;
        }
        // Simulação de validação de login
        return usuario.equals("usuario") && senha.equals("senha123");
    }

    public void cadastrarUsuario(String email, String senha) {
        if (email == null || !email.contains("@") || senha == null || senha.length() < 6) {
            throw new IllegalArgumentException("Email ou senha inválidos");
        }
            System.out.println("Usuário cadastrado com sucesso: " + email);
    }
}
