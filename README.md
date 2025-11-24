
Integraantes: Gabriel Nakamura Ogata RM560671 - 
Guilherme Costeira Braganholo RM560628 - 
Julio Cesar Dias Vilella RM560494


A solução Java do projeto NextPath é o núcleo principal da plataforma. 
 Ela centraliza todas as regras de negócio, gerencia usuários, cursos, trilhas, progresso de estudo e integra os módulos IoT, Mobile e .NET dentro da Global Solution 2025/2. 

A API Java fornece uma base sólida, segura e escalável para todos os serviços consumirem dados em tempo real. 

 

Objetivo da Solução 

Criar uma API robusta em Spring Boot, que seja: 

Segura 

Escalável 

Documentada 

Organizada 

Padronizada 

Fácil de integrar 

Ela deve servir como núcleo da plataforma NextPath, garantindo comunicação entre: 

IoT → Node-RED 

Mobile (React Native) 

Painel administrativo (.NET) 

Banco de dados Oracle 

 

Arquitetura da API 

A API segue o padrão REST e utiliza: 

Spring Boot 

Spring Web 

Spring Data JPA 

Oracle Database 

Swagger / OpenAPI 

Autenticação JWT 

Camadas bem definidas: 
 controllers → services → repositories → entities → DTOs 

Essa arquitetura garante desacoplamento e fácil manutenção. 

 

Principais Endpoints 

/usuarios 

Cadastro 

Login 

Atualização de perfil 

Exclusão 

/cursos 

Registrar curso 

Listar cursos 

Atualizar curso 

Excluir 

/trilhas 

Criar trilha de aprendizado personalizada 

Atribuir usuário à trilha 

Buscar trilhas recomendadas 

/recomendacoes 

Recomendação automática gerada pela IA 

Histórico de recomendações 

/progresso 

Registrar progresso diário 

Buscar evolução do aluno 

Calcular horas estudadas 

/iot 

Endpoint que permite receber dados vindos do Node-RED: 

luminosidade 

estudo ativo 

ambiente bom/ruim 

Exemplo: 
 POST /iot/registro 

 

Integração com IoT 

O módulo IoT coleta dados de: 

luminosidade do ambiente 

estado “estudando agora” 

horário de início 

condições adversas (luz baixa) 

Esses dados chegam via MQTT → Node-RED → API Java.
