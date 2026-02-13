package br.com.gustavo.TabelaFipeApplication;

import br.com.gustavo.TabelaFipeApplication.principal.Principal;
import br.com.gustavo.TabelaFipeApplication.services.ConsumoApi;
import br.com.gustavo.TabelaFipeApplication.services.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TabelaFipeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(TabelaFipeApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var principal = new Principal();
        principal.exibirMenu();
    }
}
