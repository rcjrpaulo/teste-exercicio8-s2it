package exercicio8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Algoritmo.run(a, b)")
class AlgoritmoTest {

    private final Algoritmo algoritmo = new Algoritmo();

    @Nested
    @DisplayName("Intercala os dígitos")
    class Intercala {

        @Test
        @DisplayName("tamanhos iguais: um dígito de A, um de B, até acabar")
        void tamanhosIguais() {
            assertEquals(1324, algoritmo.run(12, 34));
            assertEquals(12, algoritmo.run(1, 2));
            assertEquals(999999, algoritmo.run(999, 999));
        }

        @Test
        @DisplayName("A maior que B: o resto de A vai para o fim")
        void restoDeAVaiParaOFim() {
            assertEquals(1423, algoritmo.run(123, 4));
            assertEquals(152634, algoritmo.run(1234, 56));
        }

        @Test
        @DisplayName("B maior que A: o resto de B vai para o fim")
        void restoDeBVaiParaOFim() {
            assertEquals(4123, algoritmo.run(4, 123));
            assertEquals(132456, algoritmo.run(12, 3456));
        }

        @Test
        @DisplayName("a ordem importa: o primeiro dígito é sempre o de A")
        void aOrdemImporta() {
            assertEquals(1526, algoritmo.run(12, 56));
            assertEquals(5162, algoritmo.run(56, 12));
        }
    }

    @Nested
    @DisplayName("Zero")
    class Zero {

        @ParameterizedTest(name = "run({0}, {1}) = {2}")
        @CsvSource({
            "0, 0, 0",
            "5, 0, 50",
            "0, 5, 5",
            "0, 123, 123",
            "100, 20, 12000"
        })
        @DisplayName("zero é um dígito como os outros; zero à esquerda do resultado some")
        void zero(int a, int b, int esperado) {
            assertEquals(esperado, algoritmo.run(a, b));
        }
    }

    @Nested
    @DisplayName("Limite de 1.000.000")
    class Limite {

        @Test
        @DisplayName("exatamente 1.000.000 ainda é devolvido")
        void exatamenteUmMilhao() {
            assertEquals(1000000, algoritmo.run(100000, 0));
        }

        @Test
        @DisplayName("acima de 1.000.000 devolve -1")
        void acimaDeUmMilhao() {
            assertEquals(-1, algoritmo.run(100001, 0));
            assertEquals(-1, algoritmo.run(1000, 1000));
        }

        @Test
        @DisplayName("exemplo do main: 10256 e 512 dariam 15012256, então devolve -1")
        void exemploDoMain() {
            assertEquals(-1, algoritmo.run(10256, 512));
        }

        @ParameterizedTest(name = "run({0}, {1}) = -1")
        @CsvSource({
            "99999, 99999",
            "2147483647, 0",
            "0, 2147483647",
            "2147483647, 2147483647"
        })
        @DisplayName("resultado grande demais para um int também devolve -1 (antes quebrava)")
        void resultadoQueNaoCabeEmInt(int a, int b) {
            assertEquals(-1, algoritmo.run(a, b));
        }
    }

    @Nested
    @DisplayName("Números negativos (fora do enunciado: comportamento atual do código)")
    class Negativos {

        @ParameterizedTest(name = "run({0}, {1}) = {2}")
        @CsvSource({
            "-12, 34, -3142",
            "-1, 5, -51",
            "-5, 12345, -152345",
            "-1, 0, -1",
            "-2147483648, 0, -2147483648"
        })
        @DisplayName("só A negativo: o sinal vira o primeiro caractere e o resultado sai negativo")
        void soANegativo(int a, int b, int esperado) {
            assertEquals(esperado, algoritmo.run(a, b));
        }

        @Test
        @DisplayName("B negativo: o sinal cai no meio do número e dá NumberFormatException")
        void bNegativo() {
            assertThrows(NumberFormatException.class, () -> algoritmo.run(12, -34));
        }

        @Test
        @DisplayName("os dois negativos: dois sinais seguidos e dá NumberFormatException")
        void osDoisNegativos() {
            assertThrows(NumberFormatException.class, () -> algoritmo.run(-12, -34));
        }

        @Test
        @DisplayName("A negativo com resultado que não cabe em int dá NumberFormatException")
        void negativoQueNaoCabeEmInt() {
            assertThrows(NumberFormatException.class, () -> algoritmo.run(-99999, 99999));
        }
    }
}
