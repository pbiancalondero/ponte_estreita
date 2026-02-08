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
public class Ponte {

    // Capacidade máxima da ponte
    private final int CAPACIDADE_MAXIMA = 3;

    // Estado atual da ponte
    private int carrosNaPonte = 0;
    private Sentido sentidoAtual = Sentido.NENHUM;

    private int countSul = 0;
    private int countNorte = 0;
    
    private Semaphore semaforo = new Semaphore(1);
    private Semaphore sul = new Semaphore(0); 
    private Semaphore norte = new Semaphore(0);

    public void entrarNaPonte(Carro carro) throws InterruptedException {

        semaforo.acquire(); //deixa os carros na fila

        if (carrosNaPonte == 0) 
            sentidoAtual = carro.getSentido();
        

        if (sentidoAtual == carro.getSentido() && carrosNaPonte < CAPACIDADE_MAXIMA) {
            carrosNaPonte++;
            
            System.out.println(">>> [ENTRADA] " + carro + " entrou na ponte. Sentido: " + sentidoAtual + ". Total: " + carrosNaPonte);
            
            semaforo.release(); //acorda os carros
            return;
        }

        if (carro.getSentido() == Sentido.NORTE_SUL) {
            countNorte++;
            semaforo.release();
            norte.acquire();
            
        } else {
            countSul++;
            semaforo.release();
            sul.acquire();
        }
        
        
        semaforo.acquire();

        if (carrosNaPonte == 0) 
            sentidoAtual = carro.getSentido();
        

        carrosNaPonte++;
        
        System.out.println(">>> [ENTRADA] " + carro + " entrou na ponte. Sentido: " + sentidoAtual + ". Total: " + carrosNaPonte);

        semaforo.release();
    }


    public void sairDaPonte(Carro carro) throws InterruptedException {
        semaforo.acquire();

        carrosNaPonte--;
        
        System.out.println("<<< [SAÍDA]   " + carro + " saiu da ponte. Restantes: " + carrosNaPonte);

   
        if (carrosNaPonte == 0) {
            sentidoAtual = Sentido.NENHUM;
            
            System.out.println("--- PONTE VAZIA ---");


            if (carro.getSentido() == Sentido.NORTE_SUL) {
                if (countSul > 0) {
                    sentidoAtual = Sentido.SUL_NORTE;
                    int sair = Math.min(CAPACIDADE_MAXIMA, countSul);
                    countSul -= sair;
                    
                    for (int i = 0; i < sair; i++) {
                        sul.release();
                    }
                }
                
            } else {
                if (countNorte > 0) {
                    sentidoAtual = Sentido.NORTE_SUL;
                    int sair = Math.min(CAPACIDADE_MAXIMA, countNorte);
                    countNorte -= sair;
                    
                    for (int i = 0; i < sair; i++) {
                        norte.release();
                    }
                }
            }
        } 
        
        else {

            if (carro.getSentido() == Sentido.NORTE_SUL) {
                if (carrosNaPonte < CAPACIDADE_MAXIMA && countNorte > 0) {
                    countNorte--;
                    norte.release();
                }
                
            } else {
                if (carrosNaPonte < CAPACIDADE_MAXIMA && countSul > 0) {
                    countSul--;
                    sul.release();
                }
            }
        }

        semaforo.release();
    }
}