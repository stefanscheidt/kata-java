package echo;


import org.junit.jupiter.api.Test;

import static echo.Echo.echo;
import static org.assertj.core.api.Assertions.assertThat;

class EchoTest {

  @Test
  void echo_should_greet_caller() {
    assertThat(echo("caller")).isEqualTo("Hello, caller!");
  }
}
