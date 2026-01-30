/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package local.redes;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 *
 * @author gabriela.z.santos
 */
public interface EleicaoInterface extends Remote {
    void registrarCandidato(Candidato candidato) throws RemoteException;
    void computarVotos(int numeroCandidato, int quantidade) throws RemoteException;
    List<Candidato> obterApuracao() throws RemoteException;
}
