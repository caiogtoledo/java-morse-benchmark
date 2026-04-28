# Morse Code Benchmark

Benchmark que compara a decodificação de código Morse entre:
- **Java nativo**: implementação manual
- **LLM**: Gemini via LangChain4j

## Pré-requisitos

- Java 17+
- Chave da API do Gemini

## Configuração

Crie um arquivo `.env` na raiz do projeto:

```bash
cp .env.example .env
# Edite o .env e cole sua chave
```

Ou defina a variável de ambiente:

```bash
export GEMINI_API_KEY="sua_chave_aqui"
```

Obtenha a chave em: https://aistudio.google.com/app/apikey

## Compilar e Rodar

```bash
# Compilar
./gradlew compileJava

# Executar
./gradlew run
```

Ou com Java direto:
```bash
JAVA_HOME=/path/to/java17 ./gradlew run
```

## Saída

O benchmark mostra para cada frase:
- Tempo de execução (ms)
- Resultado da decodificação
- Se acertou o resultado esperado

E no final, um resumo com:
- Tempo total Java vs LLM
- Taxa de acerto
- Speedup

## Resultados

### Execução Java vs LLM

![Java Morse Decoder](assets/example.png)

![LLM Morse Decoder](assets/resume.png)
