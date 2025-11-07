package echo;

public class Echo {

  public static String echo(String input) {
    return "Hello, %s!".formatted(input);
  }

}
