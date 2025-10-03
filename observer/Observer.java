package observer;

public class Observer {

    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("Petrus");
        Cliente cliente2 = new Cliente("Julius");
        Cliente cliente3 = new Cliente("Aloki");
        Cliente cliente4 = new Cliente("Totus");

        Leilao leilao = new Leilao(100.0);

        leilao.adicionarCliente(cliente1);
        leilao.adicionarCliente(cliente2);
        leilao.adicionarCliente(cliente3);
        leilao.adicionarCliente(cliente4);

        leilao.notificarClientes();

        cliente1.oferecerLance(150.0);
        cliente2.oferecerLance(200.0);
        cliente3.oferecerLance(180.0);
        cliente4.oferecerLance(220.0);

        System.out.println(cliente1.getNome() + " ofereceu: R$ " + cliente1.getLance());
        System.out.println(cliente2.getNome() + " ofereceu: R$ " + cliente2.getLance());
        System.out.println(cliente3.getNome() + " ofereceu: R$ " + cliente3.getLance());
        System.out.println(cliente4.getNome() + " ofereceu: R$ " + cliente4.getLance());

        leilao.finalizarLeilao();
    }
}
