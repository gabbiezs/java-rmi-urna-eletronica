/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package local.redes;

import java.io.Serializable;

/**
 *
 * @author gabriela.z.santos
 */
public class Candidato implements Serializable {
    
    private int numero;
    private String nome;
    private int votos;

    public Candidato(int numero, String nome) {
        this.numero = numero;
        this.nome = nome;
        this.votos = 0;
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public int getVotos() {
        return votos;
    }

    public void adicionarVotos(int qtd) {
        this.votos += qtd;
    }

    @Override
    public String toString() {
        return numero + " - " + nome + " ---- " + votos + " votos";
    }
    
}
