# Conversor de Monedas

Challenge de Alura LATAM - Programa para convertir entre diferentes monedas usando tasas de cambio en tiempo real.

## Descripción

Este conversor de monedas permite convertir cantidades entre diferentes divisas utilizando la API de ExchangeRate-API.

## Cómo usar

1. Ejecuta el programa
2. Ingresa el código de 3 letras de la moneda origen (ejemplo: USD, EUR, MXN)
3. Ingresa el código de 3 letras de la moneda destino (ejemplo: ARS, BRL, COP)
4. Ingresa la cantidad a convertir
5. El programa mostrará el resultado de la conversión

## Requisitos

- Java 17 o superior
- Librería Gson 2.13.2

## Ejemplo de uso

```
Bienvenido al conversor de monedas, ingresa el codigo de 3 letras de la moneda que deseas convertir:
USD
Ingresa el codigo de 3 letras de la moneda a la que deseas convertir:
EUR
Ingresa la cantidad que deseas convertir:
100
100.00 USD son 92.50 EUR
```

## Estructura del proyecto

- `Main.java` - Interfaz de usuario y flujo principal
- `CurrencyConverter.java` - Lógica de conversión y llamadas a la API
- `InputValidator.java` - Validación de entradas del usuario

