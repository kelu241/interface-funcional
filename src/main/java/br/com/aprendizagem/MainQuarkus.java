package br.com.aprendizagem;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class MainQuarkus {
  public static void main(String... args) {

    Quarkus.run(Myapp.class, args);

  }

  static class Myapp implements QuarkusApplication {
    int valor = 24;

    @Override
    public int run(String... args) throws Exception {

      Predicado<Integer> comparador = x -> x == valor;

      System.out.println(comparador.comparar(valor));

      Consumidor<Integer> consumido = x -> {

        valor = x * 2;
        System.out.print("FUCKY YOU AT ALL \n");
        System.out.print(valor + "\n");

      };

      consumido.comsumir(valor);

      Funcional<Integer, Integer> func = x -> 5 * 7;

      System.out.print(func.output(valor) + "\n");

      return 0;
    }

  }

  interface Predicado<T> {
    public Boolean comparar(T t);
  }

  interface Consumidor<T> {
    public void comsumir(T t);
  }

  interface Funcional<T, K> {
    public K output(T t);
  }

}
