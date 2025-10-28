Feature: Operações de Calculadora

  Scenario: [01] Somar dois números
    Given que eu tenho dois números 5 e 3
    Then aguardo o resultado com o valor 8


  Scenario: [02] Subtrair três números
    Given que eu subtraia três números 77, 10 e 7
    Then aguardo o resultado com valor 60

  Scenario: [03]  Multiplicar quatro números
    Given que multiplique quatro números 12, 2, 4 e 1
    Then o resultado da multiplicação deve ser 96

  Scenario: [04]  Dividir três números
    Given que eu divida três números 77, 10 e 7
    Then aguardo o resultado da conta com valor 1

  Scenario: [05]  Dividir com número zero
    Given que eu divida dois números 77 e 10
    Then aguardo o resultado da conta com valor 0


  Scenario: [06] Realizar porcentagem
    Given que calculo a porcentagem de 10% de 70
    Then aguardo o resultado da porcentagem com valor 0