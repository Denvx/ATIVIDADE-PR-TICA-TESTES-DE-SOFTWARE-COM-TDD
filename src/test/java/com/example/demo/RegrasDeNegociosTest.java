package com.example.demo;

import org.junit.jupiter.api.Test;

public class RegrasDeNegociosTest {

    @Test
    public void testCalculoDesconto() {
        RegrasDeNegocios regras = new RegrasDeNegocios();
        double valorOriginal = 100.0;
        double desconto = regras.calcularDesconto(valorOriginal);
        assert(desconto == 10.0);
    }

    @Test
    public void testCalcularDescontoParaVip(){
        RegrasDeNegocios regras = new RegrasDeNegocios();
        double valorOriginal = 100.0;
        boolean isVip = true;
        double desconto = regras.calcularDesconto(valorOriginal, isVip);
        assert(desconto == 15.0);
    }

    @Test
    public void testCalcularMediaNotasAluno(){
        RegrasDeNegocios regras = new RegrasDeNegocios();
        double[] notas = {8.0, 7.5, 9.0};
        double media = regras.calcularMediaNotasAluno(notas);
        assert(media == 8.166);
    }

    @Test
    public void testAprovarMaiorQue7(){
        RegrasDeNegocios regras = new RegrasDeNegocios();
        double media = 8.0;
        boolean aprovado = regras.aprovarAluno(media);
        assert(aprovado);
    }

    @Test
    public void testVerificarReprovado(){
        RegrasDeNegocios regras = new RegrasDeNegocios();
        double media = 6.0;
        boolean aprovado = regras.aprovarAluno(media);
        assert(!aprovado);
    }
}
