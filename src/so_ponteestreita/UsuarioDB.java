/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so_ponteestreita;

/**
 *
 * @author paula
 */
public class UsuarioDB extends Thread {
    private int id;
    private PoolConexoes pool;

    public UsuarioDB(int id, PoolConexoes pool) {
        this.id = id;
        this.pool = pool;
    }

    @Override
    public void run() {
        try {
            // Tenta obter e usar uma conexão
            pool.obterConexao(this.id);
        } catch (InterruptedException e) {
            System.out.println("Usuário #" + id + " foi interrompido.");
        }
    }
}

