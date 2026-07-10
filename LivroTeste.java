import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class LivroTeste {

    @Test
    public void deveRetornarTituloDoLivro() {
        Livro livro = new Livro("Engenharia de Software");
        assertEquals("Engenharia de Software", livro.getTitulo());
    }
}
