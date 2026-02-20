# 💰 Conversor de Moedas - Desafio Alura ONE

Este é um projeto que desenvolvi para praticar o consumo de APIs externas com Java. O objetivo era criar uma ferramenta no console que busca taxas de câmbio em tempo real e faz a conversão de forma rápida.

## 🚀 O que o projeto faz
O programa oferece um menu onde você pode escolher entre diferentes conversões (de Dólar para Real, Euro para Real, e Yuan para Real). Ele se conecta à API para pegar o valor mais atualizado antes de fazer o cálculo.
* **Cotações em Tempo Real:** Utiliza a [ExchangeRate-API](https://www.exchangerate-api.com/).
* **Menu Interativo:** Escolha simples por números.
* **Tratamento de Erros:** O programa avisa se algo der errado (como moeda não encontrada ou erro de conexão) sem travar.

## 🛠️ Tecnologias Utilizadas
* **Java 25+**
* **Gson (Google):** Para conversão do JSON para objetos Java.
* **HttpClient:** Para requisições na internet.
* **Records:** Para mudar a forma que os dados aparecem.
* **ExchangeRate-API:** Fonte dos dados de câmbio.

## 📚 O que eu aprendi?
Este projeto foi bem importante para clarear o que ainda estava dificil de entender
1. **Records:** Usei para representar os dados da API de forma mais limpa do que usando os dados "brutos" da API.
2. **Map:** Entendi como lidar com as listas de "Chave e Valor" para encontrar a taxa de uma moeda específica no meio de várias outras.
3. **Arquitetura de Serviços:** Separei a lógica de busca da lógica de cálculo e da interação com o usuário. Isso deixou meu código muito mais organizado e fácil de fazer manutenções.
4. **Tratamento de Exceções** Entendi melhor como usar o try-catch para lidar com problemas que fogem do controle, como falta de internet.



## ⚙️ Como rodar o projeto
1. Clone este repositório.
2. Importe o projeto em uma IDE (usei o IntelliJ).
3. Certifique-se de ter a biblioteca Gson configurada nas dependências.
4. Obtenha sua chave em [ExchangeRate-API](https://www.exchangerate-api.com/).
5. Insira sua API Key na classe `ConsultaMoeda`.
6. Execute a classe `Main`.

## 📸 Demonstração
Aqui está um exemplo do conversor em funcionamento no console:

![Exemplo de Conversão](assets/ConversorMoedaOne.png)
---
Desenvolvido por Samuel, parte da jornada de aprendendo Java. 🚀