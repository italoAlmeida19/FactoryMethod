package sorveteria;

public class ServicoEntrega implements IServico {
    public String executar() {
        return "Entrega de sorvete efetivada";
    }
    public String cancelar() {
        return "Entrega de sorvete cancelada";
    }
}
