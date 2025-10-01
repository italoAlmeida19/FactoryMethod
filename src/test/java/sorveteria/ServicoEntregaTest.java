package sorveteria;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoEntregaTest {

    @Test
    void deveExecutarEntrega() {
        IServico servico = ServicoFactory.obterServico("Entrega");
        assertEquals("Entrega de sorvete efetivada", servico.executar());
    }

    @Test
    void deveCancelarEntrega() {
        IServico servico = ServicoFactory.obterServico("Entrega");
        assertEquals("Entrega de sorvete cancelada", servico.cancelar());
    }
}