# 🎮 Torneio de Games

Sistema desenvolvido em Java para gerenciamento de um torneio de games através do terminal. 
O programa permite cadastrar jogadores, registrar pontuações, exibir rankings, buscar participantes 
e determinar o campeão ao final da competição.

---

## 📋 Funcionalidades

* Cadastro de até 8 jogadores
* Registro de pontuação dos participantes
* Busca de jogador por nome
* Exibição de ranking ordenado por pontuação
* Determinação automática do campeão
* Validação de pontuações negativas
* Interface interativa via terminal

---

## 🛠️ Tecnologias Utilizadas

* Java
* Scanner (entrada de dados)
* Arrays
* Estruturas de repetição
* Estruturas condicionais
* Busca Linear
* Bubble Sort

---

## 📖 Menu Principal

Ao iniciar o sistema, o usuário terá acesso às seguintes opções:

```text
====== TORNEIO DE GAMES ======

1. Cadastrar Jogador
2. Registrar Pontuação
3. Exibir Ranking
4. Buscar Jogador
5. Encerrar Torneio
```

---

## ⚙️ Funcionamento

### Cadastro de Jogadores

Permite registrar até 8 participantes no torneio.

### Registro de Pontuação

Atualiza a pontuação de um jogador previamente cadastrado.

### Busca de Jogadores

Utiliza o algoritmo de Busca Linear para localizar participantes pelo nome.

### Ranking

Ordena os jogadores da maior para a menor pontuação utilizando o algoritmo Bubble Sort.

### Encerramento

Ao finalizar o torneio, o sistema identifica automaticamente o jogador com a maior pontuação e o declara campeão.

---

## 🏆 Exemplo de Utilização

```text
Digite o nome do jogador: Eryka
Jogador Eryka cadastrado com sucesso! (1/8)

Nome do jogador: Eryka
Pontuacao: 2500

Pontuacao de Eryka registrada: 250 pontos.

====== RANKING =====

1. Eryka 250 pts
```

---

## 📌 Regras do Sistema

* Máximo de 8 jogadores cadastrados.
* Não são permitidas pontuações negativas.
* Apenas jogadores cadastrados podem receber pontuação.
* O ranking é atualizado sempre que for exibido.
* O campeão é definido pela maior pontuação registrada.

---

## 👨‍💻 Conceitos Aplicados

Este projeto utiliza conceitos fundamentais de programação, incluindo:

* Variáveis e constantes
* Vetores (Arrays)
* Métodos
* Estruturas de decisão
* Estruturas de repetição
* Algoritmos de busca
* Algoritmos de ordenação
* Manipulação de entrada e saída de dados

---

## 📄 Licença

Projeto desenvolvido para fins acadêmicos e educacionais.
