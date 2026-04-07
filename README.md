# Exercício 2 — Adicionando WhatsApp (Princípio Aberto/Fechado)

Esta aplicação é a **continuação do Exercício 1**. O objetivo é adicionar um
quarto canal de notificação — **WhatsApp** — **sem modificar nenhuma classe
já existente**, demonstrando na prática o **Princípio Aberto/Fechado (OCP)**
do SOLID, que o padrão Factory Method naturalmente favorece.

## O que mudou em relação ao Exercício 1

Apenas **duas classes novas** foram adicionadas:

- `WhatsAppNotificacao` — novo *Concrete Product*
- `WhatsAppNotificacaoFactory` — novo *Concrete Creator*

E a única classe que precisou conhecer a nova fábrica foi o **cliente**
(`Main`), o que é esperado: o cliente é o ponto onde a escolha do canal é
feita. Todas as classes do exercício 1 — interface `Notificacao`, a classe
abstrata `NotificacaoFactory` e as fábricas/produtos de E-mail, SMS e Push —
ficaram **intactas**.

> Esse é exatamente o resultado que o OCP busca: o sistema fica
> **aberto para extensão** (podemos acrescentar canais novos) e
> **fechado para modificação** (não precisamos editar o que já funciona).

## Estrutura do padrão

| Papel no Factory Method | Classe                                                                              |
| ----------------------- | ----------------------------------------------------------------------------------- |
| Product (interface)     | `Notificacao`                                                                       |
| Concrete Products       | `EmailNotificacao`, `SMSNotificacao`, `PushNotificacao`, **`WhatsAppNotificacao`**  |
| Creator (abstrato)      | `NotificacaoFactory`                                                                |
| Concrete Creators       | `EmailNotificacaoFactory`, `SMSNotificacaoFactory`, `PushNotificacaoFactory`, **`WhatsAppNotificacaoFactory`** |
| Cliente                 | `Main`                                                                              |

## Como compilar e executar

Na pasta deste exercício:

```bash
javac *.java
java Main
```

### Saída esperada

```
=== Sistema de Notificacoes (Factory Method + OCP) ===

[E-MAIL] Enviando mensagem: Bem-vindo ao nosso sistema!
[SMS] Enviando mensagem: Seu codigo de verificacao e 1234.
[PUSH] Enviando mensagem: Voce tem uma nova mensagem no app.
[WHATSAPP] Enviando mensagem: Sua compra foi confirmada via WhatsApp!
```
