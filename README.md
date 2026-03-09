# 📅 Agenda Simples - Java

Sistema de agenda simples desenvolvido em Java para gerenciamento de compromissos por data e hora.

## 📋 Descrição

Este é um sistema de agenda em linha de comando que permite aos usuários agendar, verificar, alterar e visualizar compromissos organizados por mês, dia e hora. O sistema utiliza uma estrutura de dados tridimensional para armazenar compromissos ao longo de 12 meses, 31 dias e 24 horas.

## 🚀 Funcionalidades

- ✅ **Agendar compromisso**: Marque novos compromissos em datas e horários específicos
- 🔍 **Verificar compromisso**: Consulte se existe algum compromisso em uma data/hora específica
- ✏️ **Alterar compromisso**: Modifique compromissos já existentes
- 🗑️ **Limpar agenda**: Remove todos os compromissos da agenda (com confirmação)
- 📊 **Exibir agenda**: Visualize todos os compromissos agendados de forma organizada
- 🚪 **Sair**: Encerre o sistema

## 🛠️ Tecnologias Utilizadas

- Java (JDK 8 ou superior)
- Scanner (para entrada de dados do usuário)

## 📂 Estrutura do Projeto

```
agendaSimples_JAVA/
├── src/
│   └── Main.java          # Arquivo principal com toda a lógica da aplicação
├── agendaSimples_JAVA.iml # Arquivo de configuração do IntelliJ IDEA
└── README.md              # Este arquivo
```

## 💻 Como Executar

### Pré-requisitos

- JDK 8 ou superior instalado
- Terminal/Prompt de Comando

### Passos para execução

1. **Clone ou baixe o projeto**
   ```bash
   git clone <url-do-repositorio>
   ```

2. **Navegue até o diretório do projeto**
   ```powershell
   cd agendaSimples_JAVA
   ```

3. **Compile o código**
   ```powershell
   javac src/Main.java
   ```

4. **Execute o programa**
   ```powershell
   java -cp src Main
   ```

## 📖 Como Usar

### Menu Principal

Ao executar o programa, você verá o seguinte menu:

```
=== SISTEMA DE AGENDA ===
1 - Agendar compromisso
2 - Verificar compromisso
3 - Alterar compromisso
4 - Limpar agenda
5 - Exibir agenda
0 - Sair
Escolha uma opção:
```

### Exemplos de Uso

#### 1. Agendar um compromisso
- Selecione a opção `1`
- Informe o mês (1-12)
- Informe o dia (1-31)
- Informe a hora (0-23)
- Digite a descrição do compromisso

#### 2. Verificar compromisso
- Selecione a opção `2`
- Informe a data e hora desejada
- O sistema mostrará o compromisso (se existir)

#### 3. Alterar compromisso
- Selecione a opção `3`
- Informe a data e hora do compromisso existente
- Digite a nova descrição do compromisso

#### 4. Limpar agenda
- Selecione a opção `4`
- Confirme a operação digitando `S`

#### 5. Exibir agenda completa
- Selecione a opção `5`
- Todos os compromissos serão exibidos ordenadamente

## 🔧 Características Técnicas

### Estrutura de Dados

O sistema utiliza um array tridimensional:
```java
String[][][] agenda = new String[12][31][24];
```
- **Primeira dimensão**: Meses (0-11, representando janeiro a dezembro)
- **Segunda dimensão**: Dias (0-30, representando dias 1-31)
- **Terceira dimensão**: Horas (0-23, representando as 24 horas do dia)

### Constantes do Sistema

```java
MESES_NO_ANO = 12   // Número de meses
DIAS_NO_MES = 31    // Dias máximos em um mês
HORAS_NO_DIA = 24   // Horas em um dia
OPCAO_SAIR = 0      // Opção para sair do sistema
```

### Validações Implementadas

- ✔️ Validação de intervalo de datas e horas
- ✔️ Verificação de compromissos duplicados
- ✔️ Confirmação antes de substituir ou limpar dados
- ✔️ Tratamento de exceções para entrada de dados inválidos
- ✔️ Validação de compromissos vazios

## ⚠️ Limitações

- A agenda não persiste dados após o encerramento do programa
- Não suporta meses com menos de 31 dias (simplificação)
- Não valida datas reais do calendário (ex: 30 de fevereiro seria aceito)
- Apenas um compromisso por horário

## 🔮 Possíveis Melhorias Futuras

- [ ] Persistência de dados em arquivo ou banco de dados
- [ ] Validação de datas reais do calendário
- [ ] Suporte a múltiplos compromissos por horário
- [ ] Interface gráfica (GUI)
- [ ] Lembretes e notificações
- [ ] Exportação de agenda para PDF ou outros formatos
- [ ] Busca de compromissos por palavra-chave
- [ ] Categorização de compromissos (trabalho, pessoal, etc.)

## 👤 Autor

Desenvolvido como projeto educacional de Java.

## 📄 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

