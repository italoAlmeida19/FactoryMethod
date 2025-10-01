package sorveteria;

public class ServicoVendaSorvete implements IServico {
    public String executar() {
        return "Venda de sorvete efetivada";
    }
    public String cancelar() {
        return "Venda de sorvete cancelada";
    }
}
