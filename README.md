```markdown
# NumberOfIslands

Projeto em Scala 3.3.6 que resolve o problema de contagem de ilhas em uma grade 2D, com testes automatizados usando ScalaTest.

## 🧠 Descrição do Problema

Dada uma matriz 2D contendo os caracteres `'1'` (terra) e `'0'` (água), o objetivo é contar quantas ilhas existem.  
Uma ilha é formada por células de terra conectadas horizontal ou verticalmente, cercadas por água.

## 📦 Estrutura do Projeto



NumberOfIslands/
├── build.sbt
├── project/
│   └── build.properties
├── src/
│   ├── main/
│   │   └── scala/
│   │       └── numberOfIslands.scala
│   └── test/
│       └── scala/
│           └── numberOfIslandsSpec.scala

````

## 🚀 Como Executar

### Pré-requisitos

- [Scala 3](https://www.scala-lang.org/download/)
- [SBT (Scala Build Tool)](https://www.scala-sbt.org/download.html)

### Compilar o Projeto

```bash
sbt compile
````

### Executar os Testes

```bash
sbt test
```

## ✅ Funcionalidades

* Implementação funcional em Scala 3.3.6
* Algoritmo de busca em profundidade (DFS) para detecção de ilhas
* Testes abrangentes cobrindo casos normais e extremos

## 🧪 Casos de Teste Incluídos

* Grade vazia
* Grade com apenas água
* Uma única ilha grande
* Múltiplas ilhas desconectadas
* Padrão quadriculado (checkerboard)