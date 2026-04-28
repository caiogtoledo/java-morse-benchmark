# Morse Code Benchmark

Benchmark comparing Morse code decoding between:
- **Native Java**: manual implementation
- **LLM**: Gemini via LangChain4j

## Prerequisites

- Java 17+
- Gemini API Key

## Setup

Create a `.env` file in the project root:

```bash
cp .env.example .env
# Edit .env and paste your key
```

Or set the environment variable:

```bash
export GEMINI_API_KEY="your_key_here"
```

Get your key at: https://aistudio.google.com/app/apikey

## Build and Run

```bash
# Compile
./gradlew compileJava

# Run
./gradlew run
```

Or with Java directly:
```bash
JAVA_HOME=/path/to/java17 ./gradlew run
```

## Output

The benchmark shows for each phrase:
- Execution time (ms)
- Decoded result
- Whether it matches the expected result

And at the end, a summary with:
- Total time Java vs LLM
- Accuracy rate
- Speedup

## Results

### Java vs LLM Execution

![Example](assets/example.png)

![Resume](assets/resume.png)