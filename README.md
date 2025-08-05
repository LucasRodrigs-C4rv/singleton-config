# 🧠 Projeto - Singleton: Gerenciador de Configurações

Este projeto demonstra a aplicação do padrão de projeto **Singleton** em Java, garantindo que apenas uma instância da classe `ConfigManager` seja criada e usada em toda a aplicação.

## 📌 Objetivo

Centralizar as configurações da aplicação, como ambiente, modo de debug, e outros parâmetros de forma segura e única.

## 💡 Padrão Utilizado

- **Singleton**: Garante que uma classe tenha apenas uma instância e fornece um ponto de acesso global a ela.

## 🛠️ Tecnologias

- Java 17+
- IDE de sua preferência (IntelliJ, Eclipse, VSCode)

## ▶️ Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/singleton-config.git
   ```

2. Compile e execute o projeto:
   - Via terminal:
     ```bash
     javac src/br/com/gft/singleton/*.java
     java -cp src br.com.gft.singleton.Main
     ```
   - Ou use sua IDE favorita.

## ✅ Exemplo de Saída

```
Ambiente: production
Modo Debug: false
Mesma instância? true
```

## 📚 Conceito

O padrão Singleton é muito usado para gerenciar recursos globais como configurações, conexões com banco de dados, logs etc.
