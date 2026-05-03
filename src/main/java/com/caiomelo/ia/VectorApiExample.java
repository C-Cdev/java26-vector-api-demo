package com.caiomelo.ia; // Verifique se o nome do pacote bate com a pasta que você criou

import jdk.incubator.vector.IntVector;
import jdk.incubator.vector.VectorSpecies;
import java.util.Arrays;

public class VectorApiExample {


    private static final VectorSpecies<Integer> SPECIES = IntVector.SPECIES_256;

    public static void main(String[] args) {
        System.out.println("Iniciando processamento com Vector API (Java 26)...");


        int[] arrayA = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        int[] arrayB = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120};
        int[] resultado = new int[arrayA.length];

        int i = 0;


        int loopBound = SPECIES.loopBound(arrayA.length);


        for (; i < loopBound; i += SPECIES.length()) {


            IntVector vetorA = IntVector.fromArray(SPECIES, arrayA, i);
            IntVector vetorB = IntVector.fromArray(SPECIES, arrayB, i);


            IntVector vetorResultado = vetorA.add(vetorB);


            vetorResultado.intoArray(resultado, i);
        }


        for (; i < arrayA.length; i++) {
            resultado[i] = arrayA[i] + arrayB[i];
        }


        System.out.println("Soma concluída!");
        System.out.println("Resultado: " + Arrays.toString(resultado));
    }
}