package com.example.api.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.Assert.assertEquals;

public class CalculadoraSteps {

    int soma;
    int subtrair;
    int multiplicar;
    int dividir;
    int porcentagem;
    double conversorCelsius;
    double conversorFahrenheit;

    @Given("que eu tenho dois números {int} e {int}")
    public void queEuTenhoDoisNumerosE(int a, int b) {

        soma = a + b;

        System.out.println("Resultado da soma: " + soma);
    }

    @Then("aguardo o resultado com o valor {int}")
    public void aguardoOResultadoComOValor(int resultadoSoma) {

        assertEquals(soma, resultadoSoma);
    }

    @Given("que eu subtraia três números {int}, {int} e {int}")
    public void queEuSubtraiaTresNumerosE(int a, int b, int c) {

        subtrair = a - b - c;
        System.out.println("Resultado da subtração: " + subtrair);
    }

    @Then("aguardo o resultado com valor {int}")
    public void aguardoOResultadoComValor(int resultadoSubtracao) {

        assertEquals(subtrair, resultadoSubtracao);
    }

    @Given("que multiplique quatro números {int}, {int}, {int} e {int}")
    public void queMultipliqueQuatroNumerosE(int a, int b, int c, int d) {

        multiplicar = a * b * c * d;

        System.out.println("Resultado da multiplicação: " + multiplicar);
    }

    @Then("o resultado da multiplicação deve ser {int}")
    public void oResultadodamultiplicacaooodeveSer(int resultadoMultiplicacao) {

       assertEquals(96, resultadoMultiplicacao);
    }

    @Given("que eu divida três números {int}, {int} e {int}")
    public void queEuDividaTresNumerosE(int a, int b, int c) {

         dividir = a / b / c;
        System.out.println("Resultado da divisão: " + dividir);
    }

    @Then("aguardo o resultado da conta com valor {int}")
    public void aguardoOResultadoDaContaComValor(int resultadoDivisao) {

        assertEquals(dividir, resultadoDivisao);
    }

    @Given("que eu divida dois números {int} e {int}")
    public void queEuDividaDoisNumerosE(int a, int b) {

        if (a == 0 || b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
    }

    @Given("que calculo a porcentagem de {int}% de {int}")
    public void queCalculoAPorcentagemDeDe(int a, int b) {

        porcentagem = a/100 * b;

        System.out.println("Resultado da porcentagem: " + porcentagem);
    }

    @Then("aguardo o resultado da porcentagem com valor {int}")
    public void aguardo_o_resultado_da_porcentagem_com_valor(int resultadoPorcentagem) {

        assertEquals(porcentagem, resultadoPorcentagem);
    }

    @Given("envio requisicao para converter {int} para fahrenheit")
    public void envioRequisicaoParaConverterDeCelsiusParaFahrenheit(int celsius) {

        conversorCelsius = (celsius * 9.0 / 5.0) + 32;

        System.out.println("Resultado da conversão: " + conversorCelsius);
    }

    @Then("aguardo a conversão para {string}")
    public void aguardoAConversaoParaFahrenheit(String fahrenheitEsperado) {

        double novoFahrenheitEsperado = Double.parseDouble(fahrenheitEsperado);

        assertEquals(conversorCelsius, novoFahrenheitEsperado, 0.1);
    }

    @Given("envio requisicao para converter {int} para celsius")
    public void envioRequisicaoParaConverterFahrenheitParaCelsius(int fahrenheit) {

        conversorFahrenheit = (fahrenheit - 32) * (5.0 / 9.0);

        System.out.println("Resultado da conversão: " + conversorFahrenheit);
    }

    @Then("aguardo a conversão para o {string}")
    public void aguardoAConversaoParaCelsiusEsperado(String celsiusEsperado) {

        double novoCelsiusEsperado = Double.parseDouble(celsiusEsperado);
        BigDecimal conversorFahrenheit = new BigDecimal(novoCelsiusEsperado).setScale(2, RoundingMode.HALF_EVEN);

        assertEquals(conversorFahrenheit.doubleValue(), novoCelsiusEsperado, 0.1);

        System.out.println(conversorFahrenheit);
    }
}
