Feature: Calculadora Completa

  Scenario Outline: Validar conversor de temperatura de Celsius para Fahrenheit
    Given envio requisicao para converter <celsius> para fahrenheit
    Then aguardo a conversão para <fahrenheitEsperado>

    Examples:
      | celsius | fahrenheitEsperado |
      | 11      | "51.8"             |
      | 19      | "66.2"             |
      | 25      | "77.0"             |
      | 123     | "253.4"            |


  Scenario Outline: Validar conversor de temperatura de Fahrenheit para Celsius
    Given envio requisicao para converter <fahrenheit> para celsius
    Then aguardo a conversão para o <celsiusEsperado>

    Examples:
      | fahrenheit | celsiusEsperado |
      | 56         | "13.33"         |
      | 85         | "29.44"         |
      | 127        | "52.77"         |
      | 222        | "105.55"        |


