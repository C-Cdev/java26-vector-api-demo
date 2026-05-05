package com.caiomelo.ia;

import jdk.incubator.vector.IntVector;
import jdk.incubator.vector.VectorOperators;
import jdk.incubator.vector.VectorSpecies;
import java.util.Random;

public class VectorBenchmark {
    private static final VectorSpecies<Integer> SPECIES = IntVector.SPECIES_256;

    public static void main(String[] args) {
        int tamanho = 50_000_000;
        int[] arrayA = new int[tamanho];
        int[] arrayB = new int[tamanho];
        int[] resultadoEscalar = new int[tamanho];
        int[] resultadoVetorial = new int[tamanho];

        System.out.println("Gerando 50 milhões de números para a Batalha Final... Aguarde.");
        Random random = new Random();
        for (int i = 0; i < tamanho; i++) {
            arrayA[i] = random.nextInt(100);
            arrayB[i] = random.nextInt(100);
        }

        System.out.println("Esquentando o motor do Java (Warm-up)...");
        for (int rodada = 0; rodada < 10; rodada++) {

            for (int i = 0; i < tamanho; i++) {

                resultadoEscalar[i] = (arrayA[i] * arrayB[i]) ^ (arrayA[i] - arrayB[i]);
            }


            int loopBound = SPECIES.loopBound(tamanho);
            for (int i = 0; i < loopBound; i += SPECIES.length()) {
                var vetorA = IntVector.fromArray(SPECIES, arrayA, i);
                var vetorB = IntVector.fromArray(SPECIES, arrayB, i);


                var multiplicacao = vetorA.mul(vetorB);
                var subtracao = vetorA.sub(vetorB);
                var resultado = multiplicacao.lanewise(VectorOperators.XOR, subtracao);

                resultado.intoArray(resultadoVetorial, i);
            }
        }

        System.out.println("\n--- CORRIDA DE PERFORMANCE FINAL (FÓRMULA COMPLEXA) ---");


        long inicioEscalar = System.currentTimeMillis();
        for (int i = 0; i < tamanho; i++) {
            resultadoEscalar[i] = (arrayA[i] * arrayB[i]) ^ (arrayA[i] - arrayB[i]);
        }
        long tempoEscalar = System.currentTimeMillis() - inicioEscalar;


        long inicioVetorial = System.currentTimeMillis();
        int loopBound = SPECIES.loopBound(tamanho);
        for (int i = 0; i < loopBound; i += SPECIES.length()) {
            var vetorA = IntVector.fromArray(SPECIES, arrayA, i);
            var vetorB = IntVector.fromArray(SPECIES, arrayB, i);

            var multiplicacao = vetorA.mul(vetorB);
            var subtracao = vetorA.sub(vetorB);
            var resultado = multiplicacao.lanewise(VectorOperators.XOR, subtracao);

            resultado.intoArray(resultadoVetorial, i);
        }
        for (int i = loopBound; i < tamanho; i++) {
            resultadoVetorial[i] = (arrayA[i] * arrayB[i]) ^ (arrayA[i] - arrayB[i]);
        }
        long tempoVetorial = System.currentTimeMillis() - inicioVetorial;


        System.out.println("🏆 RESULTADOS FINAIS 🏆");
        System.out.println("Tempo Escalar (Antigo): " + tempoEscalar + " milissegundos");
        System.out.println("Tempo Vetorial (SIMD) : " + tempoVetorial + " milissegundos");
    }
}