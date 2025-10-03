package observer;

/**
 * Observador concreto.
 * Representa o cliente que participa do leilão.
 */
public class Cliente implements ICliente {

    private String nome;
    private double lance;

    public Cliente() {
        this.nome = "sem nome";
        this.lance = 0.0;
    }

    public Cliente(String nome) {
        this.nome = nome;
        this.lance = 0.0;
    }

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Cliente " + nome + " recebeu a mensagem: " + mensagem);
    }

    public void oferecerLance(double valor) {
        this.lance = valor;
    }

    public double getLance() {
        return lance;
    }

    public String getNome() {
        return nome;
    }
}
