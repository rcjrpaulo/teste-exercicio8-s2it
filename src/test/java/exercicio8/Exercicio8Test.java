package exercicio8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exercicio8 (programa de exemplo)")
class Exercicio8Test {

    private final PrintStream saidaOriginal = System.out;
    private ByteArrayOutputStream saida;

    @BeforeEach
    void capturaASaida() {
        saida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void devolveASaida() {
        System.setOut(saidaOriginal);
    }

    @Test
    @DisplayName("main mostra a saída do algoritmo para 10256 e 512")
    void mainMostraASaida() {
        Exercicio8.main(new String[0]);

        assertEquals("Saída do Algoritmo: -1" + System.lineSeparator(), saida.toString(StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("a classe continua com o construtor público padrão, como o NetBeans gerou")
    void construtorPadrao() throws Exception {
        assertNotNull(Exercicio8.class.getConstructor().newInstance());
    }
}
