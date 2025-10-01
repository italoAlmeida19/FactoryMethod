package sorveteria;

public class ServicoAdicionarCobertura implements IServico {
    public String executar() {
        return "Cobertura adicionada ao sorvete";
    }
    public String cancelar() {
        return "Adição de cobertura cancelada";
    }
}
