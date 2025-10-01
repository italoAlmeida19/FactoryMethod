package sorveteria;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoVendaSorveteTest {

    @Test
    void deveExecutarVenda() {
        IServico servico = ServicoFactory.obterServico("VendaSorvete");
        assertEquals("Venda de sorvete efetivada", servico.executar());
    }

    @Test
    void deveCancelarVenda() {
        IServico servico = ServicoFactory.obterServico("VendaSorvete");
        assertEquals("Venda de sorvete cancelada", servico.cancelar());
    }
}