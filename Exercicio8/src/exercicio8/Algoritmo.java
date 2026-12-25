/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio8;

import java.math.BigInteger;

/**
 *
 * @author paulo
 */
public class Algoritmo {

    private static final BigInteger LIMIT = BigInteger.valueOf(1000000);

    public int run (int a, int b)
    {
        String stringNumberA = String.valueOf(a);
        String stringNumberB = String.valueOf(b);
        int sizeOfA = stringNumberA.length();
        int sizeOfB = stringNumberB.length();
        int sizeOfSmaller;
        int sizeOfBigger;
        String biggestStringNumber;
        
        if (sizeOfA < sizeOfB) {
            sizeOfSmaller = sizeOfA;
            sizeOfBigger = sizeOfB;
            biggestStringNumber = stringNumberB;
        } else {
            sizeOfSmaller = sizeOfB;
            sizeOfBigger = sizeOfA;
            biggestStringNumber = stringNumberA;
        }
        
        String stringResult = "";
        for (int i = 0; i < sizeOfSmaller; i++) {
            stringResult  = stringResult + stringNumberA.charAt(i) + stringNumberB.charAt(i);
        }
        
        for (;sizeOfSmaller < sizeOfBigger; sizeOfSmaller++) {
            stringResult = stringResult + biggestStringNumber.charAt(sizeOfSmaller);
        }
        
        // BigInteger na comparação: o resultado pode ter até 20 dígitos e não caber em int nem em long.
        if (new BigInteger(stringResult).compareTo(LIMIT) > 0) {
            return -1;
        }
        
        return Integer.parseInt(stringResult);
    }        
}
