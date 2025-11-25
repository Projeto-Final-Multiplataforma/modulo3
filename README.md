# Lambda Consumer Kafka

## 🛠 Implementação

- **Tecnologias:** Java, Spring Boot, Spring Cloud Stream Kafka.
- **Componente Principal:** `MensagemRecebidaFunction` (Bean do tipo `Consumer`).
- **Configuração Kafka:**
  - **Tópico:** `mensagem.recebidas`
  - **Grupo de Consumo:** `mensagens-group`
- **Fluxo:** A aplicação escuta o tópico especificado e, ao receber uma mensagem, deserializa o JSON para o objeto `MensagemRecebidaDto` e exibe o conteúdo no log.

## 🚀 Como Executar

O projeto utiliza **Docker Compose** para orquestrar a aplicação e suas dependências (Zookeeper e Kafka).

### Pré-requisitos
- Docker e Docker Compose instalados.

### Passos para execução
1. Na raiz do diretório do projeto, execute o comando para construir e subir os containers:
   ```bash
   docker-compose up --build
   ```

2. O ambiente subirá os seguintes serviços:
   - **zookeeper**: Porta `2181`
   - **kafka**: Porta `9092`
   - **app (consumer)**: A aplicação consumidora conectada ao Kafka.


## 🔄 Pipeline CI/CD

O repositório conta com um pipeline de automação configurado via **GitHub Actions** no arquivo `.github/workflows/build-deploy.yaml`.

- **Disparo:** Ocorre automaticamente a cada `push` na branch `main`.
- **Etapas do Workflow:**
  1. **Checkout no Github:** Obtém o código fonte mais recente.
  2. **Login DockerHub:** Autentica no registro de containers usando secrets configuradas.
  3. **Build:** Constrói a imagem Docker da aplicação.
  4. **Deploy:** Envia a imagem gerada para o DockerHub 
