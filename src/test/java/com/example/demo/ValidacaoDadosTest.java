package com.example.demo;

import org.junit.jupiter.api.Test;

public class ValidacaoDadosTest {

    @Test
    public void testLoginValido(){
        	ValidacaoDados validacao = new ValidacaoDados();
        	boolean resultado = validacao.validarLogin("usuario", "senha123");
        	assert(resultado);
    }

    @Test
    public void testLoginInvalido(){
        	ValidacaoDados validacao = new ValidacaoDados();
        	boolean resultado = validacao.validarLogin("usuario", "senhaErrada");
        	assert(!resultado);
    }

    @Test
    public void testLoginVazio(){
        	ValidacaoDados validacao = new ValidacaoDados();
        	boolean resultado = validacao.validarLogin("", "senha123");
        	assert(!resultado);
    }

    @Test
    public void testSenhaVazia(){
        ValidacaoDados validacao = new ValidacaoDados();
        boolean resultado = validacao.validarLogin("usuario", "");
        assert(!resultado);
    }

    @Test
    public void testCadastrarUsuarioEmailValido(){
        String email = "denver@gmail.com";
        String senha = "senha123";
        boolean resultado = true;
    }

    @Test
    public void testCadastrarUsuarioEmailInvalido() {
        String email = "denvergmail.com";
        String senha = "senha123";
        boolean resultado = false;
    }
}
