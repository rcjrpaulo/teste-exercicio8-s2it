# teste-exercicio8-s2it

Exercício 8 de um teste técnico de 2018, em Java.

O algoritmo recebe dois inteiros e intercala os dígitos deles, um de cada vez: `12` e `34` viram
`1324`. Quando um número acaba, o resto do outro vai para o fim. Se o resultado passar de
1.000.000, devolve `-1`.

## Como rodar

Precisa do Java 17 ou mais novo.

```bash
javac -d out Exercicio8/src/exercicio8/*.java
java -cp out exercicio8.Exercicio8
```

Também abre no NetBeans como projeto Ant (`Exercicio8/`).

Atualizado em dezembro de 2026: Java 8 → 17 e saída de compilação fora do Git.
