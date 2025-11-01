package application;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Program {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(3,4,5,10,7);

        //isso é criar um stream a partir da lista;
        Stream<Integer> st1 = list.stream().map(x -> x * 10);

        // operação terminal: toArray
        // converte minha stream para vetor
        System.out.println(Arrays.toString(st1.toArray()));

        Stream<String> st2 = Stream.of("Maria", "Alex", "Bob");
        System.out.println(Arrays.toString(st2.toArray()));

        //iterate : quem é o primeiro elemento da stream?
        // 0
        //qual a função de iteração de geração dos prox elementos?
        // x que leva x mais 2
        Stream<Integer> st3 = Stream.iterate(0,x -> x + 2);
        //isso resulta num stream potencialmente infinito
        //como limitar e processar a quantidade que queremos:
        System.out.println(Arrays.toString(st3.limit(10).toArray()));

        //sequencia de Fibonacci com streams:
        Stream<Long> st4 = Stream.iterate(new Long[] {0L, 1L}, p -> new Long[] {p[1], p[0]+p[1]}).map(p -> p[0]);
        System.out.println(Arrays.toString(st4.limit(15).toArray()));
    }
}
