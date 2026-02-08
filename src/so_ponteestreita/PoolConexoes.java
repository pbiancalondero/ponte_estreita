/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so_ponteestreita;

import java.util.concurrent.Semaphore;

/**
 *
 * @author paula
 */
public class PoolConexoes {
    
    // O semáforo é inicializado com o número de recursos disponíveis (conexões)
    private final Semaphore semaforo = new Semaphore(4);

    // Simula a obtenção de uma conexão
    public void obterConexao(int idUsuario) throws InterruptedException {
        // 1. Pede uma "permissão" (conexão) ao semáforo.
        // Se o contador for 0, esta thread irá bloquear aqui.
        semaforo.acquire();
        
        // Se chegou aqui, é porque conseguiu a permissão
        try {
            System.out.println("[+] Usuário #" + idUsuario + " OBTEVE conexão. Conexões restantes: " + semaforo.availablePermits());
            // Simula o tempo que o usuário fica usando a conexão
            Thread.sleep(2000 + (long)(Math.random() * 3000));
        } finally {
            // 2. Devolve a permissão, independentemente do que aconteceu.
            // O "finally" garante que a conexão seja devolvida mesmo se um erro ocorrer.
            System.out.println("[-] Usuário #" + idUsuario + " LIBEROU conexão.");
            semaforo.release();
        }
    }
}

