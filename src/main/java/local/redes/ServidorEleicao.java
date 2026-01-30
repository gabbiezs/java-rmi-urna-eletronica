/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package local.redes;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gabriela.z.santos
 */
public class ServidorEleicao implements EleicaoInterface {
    
    private final List<Candidato> candidatos = new ArrayList<>();

    public ServidorEleicao() {

        candidatos.add(new Candidato(10, "Joao Marcio"));
        candidatos.add(new Candidato(22, "Rita Maria"));
        candidatos.add(new Candidato(40, "Vitor Melo"));
        candidatos.add(new Candidato(50, "Augusto Patto"));

        new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(5000);
                    exibirApuracao();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public synchronized void registrarCandidato(Candidato candidato) {
        candidatos.add(candidato);
        System.out.println("Candidato cadastrado: " + candidato.getNome());
    }

    @Override
    public synchronized void computarVotos(int numeroCandidato, int quantidade) {
        for (Candidato c : candidatos) {
            if (c.getNumero() == numeroCandidato) {
                c.adicionarVotos(quantidade);
                System.out.println("Recebido " + quantidade + " votos para " + c.getNome());
                return;
            }
        }
        System.out.println("Candidato numero " + numeroCandidato + " nao encontrado.");
    }

    @Override
    public synchronized List<Candidato> obterApuracao() {
        return new ArrayList<>(candidatos);
    }

    private synchronized void exibirApuracao() {
        System.out.println("\nApuracao Atual:");
        for (Candidato c : candidatos) {
            System.out.println(c);
        }
        System.out.println("--------------------------------------------");
    }

    public static void main(String[] args) {
        try {
            ServidorEleicao servidor = new ServidorEleicao();
            EleicaoInterface stub = (EleicaoInterface) UnicastRemoteObject.exportObject(servidor, 0);
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.bind("EleicaoService", stub);
            System.out.println("Servidor de Eleicao pronto e aguardando urnas...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
