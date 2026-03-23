package br.com.projeto.Screenmatch;

import br.com.projeto.Screenmatch.model.DadosSerie;
import br.com.projeto.Screenmatch.service.ConsumoApi;
import br.com.projeto.Screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {
	public static void main(String[] args) {SpringApplication.run(ScreenmatchApplication.class, args);}
	@Override
	public void run(String... args) throws Exception {
		var consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=43d860e6");
		System.out.println(json);
		ConverteDados conersor = new ConverteDados();
		DadosSerie dados = conersor.obterDados(json, DadosSerie.class);
		System.out.println(dados);


	}
}
