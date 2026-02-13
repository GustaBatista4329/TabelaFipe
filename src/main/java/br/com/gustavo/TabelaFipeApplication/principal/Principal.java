package br.com.gustavo.TabelaFipeApplication.principal;

import br.com.gustavo.TabelaFipeApplication.models.Anos;
import br.com.gustavo.TabelaFipeApplication.models.Carro;
import br.com.gustavo.TabelaFipeApplication.models.Dados;
import br.com.gustavo.TabelaFipeApplication.models.Modelos;
import br.com.gustavo.TabelaFipeApplication.services.ConsumoApi;
import br.com.gustavo.TabelaFipeApplication.services.ConverteDados;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.yaml.snakeyaml.util.UriEncoder;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private final Scanner leitor = new Scanner(System.in);
    private final ConsumoApi consumoApi = new ConsumoApi();
    private final ConverteDados converteDados = new ConverteDados();
    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/";
    private ObjectMapper mapper = new ObjectMapper();

    private String tipoVeiculo;

    public void exibirMenu() throws JsonProcessingException {
        System.out.println("""
                -----ESCOLHA O TIPO DO VEÍCULO-----
                1. carros
                2. motos
                3. caminhoes
                """);
        System.out.println("Faça a escolha:");
        int escolhaTipoVeiculo = leitor.nextInt();
        leitor.nextLine();

        escolherTipoVeiculo(escolhaTipoVeiculo);

        String url = UriEncoder.encode(ENDERECO + this.tipoVeiculo);
        String json = consumoApi.obterDados(url);
        var dados = converteDados.obterLista(json, Dados.class);
        System.out.println(json);
        dados.stream()
                .sorted(Comparator.comparing(Dados::nome))
                .forEach(d -> System.out.printf("código: %s, nome: %s\n", d.codigo(), d.nome()));

        System.out.println("Digite o código da marca do carro que quer visualizar:");
        var codigoMarca = leitor.nextInt();
        leitor.nextLine();
        url = UriEncoder.encode(url + "/" + codigoMarca + "/modelos");
        System.out.println(url);
        json = consumoApi.obterDados(url);
        var dadosModelos = converteDados.obterDados(json, Modelos.class);
        dadosModelos.modelos().stream()
                .sorted(Comparator.comparing(Dados::nome))
                .forEach(System.out::println);

        System.out.println("Agora escolha o código do modelo: ");
        var codigoModelo = leitor.nextInt();
        leitor.nextLine();
        url = UriEncoder.encode(url + "/" + codigoModelo + "/anos");
        System.out.println(url);
        json = consumoApi.obterDados(url);
        var dadosAno = converteDados.obterLista(json, Dados.class);

//        dadosAno.stream()
//                .sorted(Comparator.comparing(Dados::nome))
//                .forEach(d -> {
//                    System.out.println("codigo: " + d.codigo() + " (" + d.nome() + ")");
//                });


        String finalUrl = url;
        dadosAno.stream()
                .sorted(Comparator.comparing(Dados::nome))
                .forEach(d -> {
                    String newUrl = UriEncoder.encode(finalUrl + "/" + d.codigo());
                    var newJson = consumoApi.obterDados(newUrl);
                    var dadosCarro = converteDados.obterDados(newJson, Carro.class);
                    System.out.println("valor: R$" + dadosCarro.valor() + ", marca: " + dadosCarro.marca()
                            + ", modelo: " + dadosCarro.modelo() + ", anoModelo: " + dadosCarro.anoModelo()
                            + ", combustivel: " + dadosCarro.combustivel());
                });


    }

    private void escolherTipoVeiculo(Integer tipoVeiculo) {
        switch (tipoVeiculo) {
            case 1: {
                this.tipoVeiculo = "carros/marcas";
                break;
            }
            case 2: {
                this.tipoVeiculo = "motos/marcas";
                break;
            }
            case 3: {
                this.tipoVeiculo = "caminhoes/marcas";
                break;
            }
        }
    }
}
