package sorveteria;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoAdicionarCoberturaTest {

    @Test
    void deveExecutarAdicaoCobertura() {
        IServico servico = ServicoFactory.obterServico("AdicionarCobertura");
        assertEquals("Cobertura adicionada ao sorvete", servico.executar());
    }

    @Test
    void deveCancelarAdicaoCobertura() {
        IServico servico = ServicoFactory.obterServico("AdicionarCobertura");
        assertEquals("Adição de cobertura cancelada", servico.cancelar());
    }
}