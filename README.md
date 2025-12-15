# Hello World Multi-Language Greeting Application

A Maven-based Java application that greets users in multiple languages using ASCII art rendering.

## Features

- Supports 5 languages: Hungarian (default), English, Spanish, French, and German
- Uses ASCIIRender library for enhanced text output
- Creates an executable JAR file
- Default language is Hungarian if not specified

## Prerequisites

- Java JDK 11 or higher
- Apache Maven
- IntelliJ IDEA (recommended)

## Building the Project

### Using IntelliJ IDEA

1. Open IntelliJ IDEA
2. Click "Open" and select the project folder
3. Wait for Maven to download dependencies
4. Open the Maven tool window (View → Tool Windows → Maven)
5. Run: Lifecycle → clean → package
6. The executable JAR will be created in the `target` folder as `hello-world-jar-with-dependencies.jar`

### Using Command Line

```bash
mvn clean package
```

The executable JAR will be created in the `target` folder.

## Running the Application

### Basic Usage

```bash
java -jar target/hello-world-jar-with-dependencies.jar <name> [language]
```

### Examples

**Default language (Hungarian):**
```bash
java -jar target/hello-world-jar-with-dependencies.jar John
```
Output: `Szia, John!`

**English:**
```bash
java -jar target/hello-world-jar-with-dependencies.jar John english
```
Output: `Hello, John!`

**Spanish:**
```bash
java -jar target/hello-world-jar-with-dependencies.jar Maria spanish
```
Output: `Hola, Maria!`

**French:**
```bash
java -jar target/hello-world-jar-with-dependencies.jar Pierre french
```
Output: `Bonjour, Pierre!`

**German:**
```bash
java -jar target/hello-world-jar-with-dependencies.jar Hans german
```
Output: `Hallo, Hans!`

**Unknown language (error):**
```bash
java -jar target/hello-world-jar-with-dependencies.jar John italian
```
Output: `Error: Unknown language 'italian'.`

## Supported Languages

- `hungarian` - Szia (default)
- `english` - Hello
- `spanish` - Hola
- `french` - Bonjour
- `german` - Hallo

## Project Structure

```
PROGRAMMING TECH ASSIGNMENT/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── helloworld/
│                   └── HelloWorld.java
└── target/
    └── hello-world-jar-with-dependencies.jar (after build)
```

## Dependencies

- **ASCIIRender** (com.indvd00m.ascii.render:ascii-render:2.2.0) - For ASCII art text rendering
