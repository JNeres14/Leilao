package observer;

import java.util.ArrayList;
import java.util.List;

public class Leilao implements ILoja {

    private List<ICliente> clientes;
    private double precoMinimo;

    public Leilao(double precoMinimo) {
        this.clientes = new ArrayList<>();
        this.precoMinimo = precoMinimo;
    }

    @Override
    public void adicionarCliente(ICliente ic) {
        clientes.add(ic);
    }

    @Override
    public void removerCliente(ICliente ic) {
        clientes.remove(ic);
    }

    @Override
    public void notificarClientes() {
        for (ICliente i : clientes){
            i.atualizar("Início do leilão | Lance mínimo: R$ " + precoMinimo);
        }
    }

    public void finalizarLeilao() {
        Cliente vencedor = null;
        double maiorLance = precoMinimo;

        for (ICliente obs : clientes) {
            if (obs instanceof Cliente) {
                Cliente c = (Cliente) obs;
                if (c.getLance() > maiorLance) {
                    maiorLance = c.getLance();
                    vencedor = c;
                }
            }
        }

        if (vencedor != null) {
            for (ICliente obs : clientes) {
                obs.atualizar("Vencedor: " + vencedor.getNome() + " com lance de R$ " + maiorLance);
            }
        } else {
            for (ICliente obs : clientes) {
                obs.atualizar("Nenhum lance válido. Leilão encerrado sem vencedor.");
            }
        }
    }
}
