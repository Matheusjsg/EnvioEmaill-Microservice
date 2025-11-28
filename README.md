📧 Email Confirmation API – Spring Boot

Uma API desenvolvida em Java + Spring Boot para envio de e-mails de confirmação de cadastro.
A aplicação recebe solicitações de cadastro, gera um token/código de verificação, envia o e-mail ao usuário e valida a confirmação através de um endpoint dedicado.

Ideal para integrar em sistemas de autenticação, microsserviços ou portais de cadastro.

🚀 Tecnologias Utilizadas

Java 17+

Spring Boot (Web, Validation, Mail, Security)

JWT para geração de tokens de confirmação

RabbitMQ (para envio assíncrono)

Maven

--

📌 Funcionalidades

✔ Enviar e-mail de confirmação de cadastro
✔ Gerar token JWT ou código numérico para verificação
✔ Validar token/código e confirmar conta
✔ Envio síncrono ou assíncrono com RabbitMQ
✔ Logs detalhados
✔ Estrutura pensada para microsserviços

--

📨 Fluxo de funcionamento

O usuário se cadastra no seu sistema principal.

Esse sistema chama /send-confirmation.

A API gera um token/código e envia o e-mail.

O usuário clica no link recebido.

O link chama o endpoint /confirm.

A conta do usuário é confirmada.

--

🐇 RabbitMQ

Se o projeto estiver usando fila:

O serviço principal envia uma mensagem para a fila email.confirmation.

A API processa a fila e envia o e-mail.

Sistema mais performático e desacoplado.


📄 Licença

Este projeto está sob a licença MIT.
Sinta-se à vontade para usar, estudar e melhorar.