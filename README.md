# teste-exercicio8-s2it

Exercício 8 de um teste técnico de 2018, em Java.

O algoritmo recebe dois inteiros e intercala os dígitos deles, um de cada vez: `12` e `34` viram
`1324`. Quando um número acaba, o resto do outro vai para o fim. Se o resultado passar de
1.000.000, devolve `-1`.

## Regras

Tudo está em `Algoritmo.run(a, b)`, no arquivo `Exercicio8/src/exercicio8/Algoritmo.java`.

1. **Intercalar.** O resultado começa com o primeiro dígito de `a`, depois o primeiro de `b`, depois
   o segundo de `a`, o segundo de `b`, e assim vai (primeiro `for`). `run(12, 34)` dá `1324`.
   A ordem importa: `run(56, 12)` dá `5162`.
2. **Tamanhos diferentes.** Quando o número menor acaba, o resto do maior vai para o fim
   (segundo `for`). `run(123, 4)` dá `1423` e `run(4, 123)` dá `4123`.
3. **Limite.** Resultado maior que 1.000.000 devolve `-1` (o `if` do fim). Exatamente 1.000.000
   ainda é devolvido: `run(100000, 0)` dá `1000000`, e `run(100001, 0)` dá `-1`.
4. **Exemplo do `main`.** `10256` e `512` dariam `15012256`, que passa do limite. Por isso o
   programa mostra `Saída do Algoritmo: -1`.
5. **Zero.** Zero é um dígito como os outros: `run(5, 0)` dá `50`. Zero à esquerda do resultado
   some, porque o texto vira número no fim: `run(0, 123)` dá `123` e `run(0, 0)` dá `0`.
6. **Resultado que não cabe em `int`.** Números grandes podem dar um resultado maior que
   2.147.483.647, como `run(99999, 99999)` (9.999.999.999). Isso também passa do limite, então
   devolve `-1`. A comparação usa `BigInteger` por causa disso.
7. **Números negativos.** O enunciado só fala de números positivos e o código não trata o sinal de
   menos: ele entra na intercalação como se fosse um dígito (`String.valueOf`).
   - Só `a` negativo: o sinal fica na frente e o resultado sai negativo. `run(-12, 34)` dá `-3142`.
     Um resultado negativo nunca passa do limite. Se ele não couber em `int`, dá
     `NumberFormatException` (`run(-99999, 99999)`).
   - `b` negativo, ou os dois: o sinal cai no meio do número e dá `NumberFormatException`
     (`run(12, -34)`, `run(-12, -34)`).

## Como rodar

Precisa do Java 17 ou mais novo.

```bash
javac -d out Exercicio8/src/exercicio8/*.java
java -cp out exercicio8.Exercicio8
```

Também abre no NetBeans como projeto Ant (`Exercicio8/`).

## Como testar

Só precisa do Java 17 e de internet na primeira vez (o `mvnw` baixa o Maven sozinho).

```bash
./mvnw test
```

No Windows: `mvnw.cmd test`.

Os testes ficam em `src/test/java`, fora da pasta do NetBeans, e usam JUnit. O JaCoCo mede a
cobertura e o comando falha se ela ficar abaixo de 99% em linhas ou em desvios (hoje está em 100%).
O relatório fica em `target/site/jacoco/index.html`.

Atualizado em dezembro de 2026: Java 8 → 17, saída de compilação fora do Git, testes com cobertura
e correção do resultado que não cabia em `int` (antes dava erro, agora devolve `-1`).
