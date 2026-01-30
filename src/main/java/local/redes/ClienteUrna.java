/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package local.redes;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author gabriela.z.santos
 */
public class ClienteUrna {
    
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            EleicaoInterface stub = (EleicaoInterface) registry.lookup("EleicaoService");
            Scanner sc = new Scanner(System.in);

            int opcao;
            do {
                System.out.println("\nUrna Java");
                System.out.println("--------------");
                System.out.println("1 - Cadastrar candidato");
                System.out.println("2 - Computar votos");
                System.out.println("3 - Exibir apuracao parcial");
                System.out.println("4 - Sair");
                System.out.print("Escolha uma opcao: ");
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1 -> {
                        System.out.print("Nome do candidato: ");
                        String nome = sc.nextLine();
                        System.out.print("Numero do candidato: ");
                        int numero = sc.nextInt();
                        Candidato c = new Candidato(numero, nome);
                        stub.registrarCandidato(c);
                        System.out.println("Candidato cadastrado com sucesso!");
                    }
                    case 2 -> {
                        System.out.print("Numero do candidato: ");
                        int numero = sc.nextInt();
                        System.out.print("Quantidade de votos: ");
                        int qtd = sc.nextInt();
                        stub.computarVotos(numero, qtd);
                        System.out.println("Votos enviados com sucesso!");
                    }
                    case 3 -> {
                        List<Candidato> lista = stub.obterApuracao();
                        System.out.println("\nApuracao Parcial:");
                        for (Candidato c : lista) {
                            System.out.println(c);
                        }
                    }
                    case 4 -> System.out.println("Encerrando urna...");
                    default -> System.out.println("Opção invalida!");
                }
            } while (opcao != 4);

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
