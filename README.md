# 🚗 Ponte Estreita — Controle de Concorrência com Semáforos

Projeto desenvolvido para a disciplina **Sistemas Operacionais II**, com o objetivo de implementar controle de concorrência utilizando **threads** e **semáforos em Java**.

---

## Descrição do Problema

Em uma região montanhosa existe uma ponte estreita que conecta dois lados de um cânion. A ponte possui restrições críticas:

### Capacidade limitada
- No máximo **3 veículos** podem estar simultaneamente na ponte.

### Mão única
- A ponte permite apenas **um sentido por vez**:
  - NORTE → SUL
  - SUL → NORTE

### Regras de funcionamento

1. Um veículo só pode entrar se:
   - houver espaço disponível na ponte;
   - o sentido atual for o mesmo ou a ponte estiver vazia.

2. Quando o primeiro carro entra:
   - ele define o sentido da ponte.

3. Quando o último carro sai:
   - o sentido volta para `NENHUM`.

4. Fairness (Justiça):
   - Evitar starvation.
   - Quando a ponte esvazia, dar prioridade ao sentido oposto se houver carros esperando.

5. O sistema deve evitar:
   - deadlocks
   - violações de capacidade
   - conflitos de sentido.

---

## Objetivo da Atividade

Implementar o controle de acesso concorrente utilizando:

- Threads (`Thread`)
- Semáforos (`java.util.concurrent.Semaphore`)
- Exclusão mútua
- Sincronização de fluxo

---

## Conceitos de Sistemas Operacionais Aplicados

- Programação concorrente
- Exclusão mútua
- Sincronização entre threads
- Fairness (justiça de escalonamento)
- Deadlock avoidance
- Controle de acesso a recurso compartilhado
- Semáforos binários e de contagem

---

## Estrutura das Classes

### Carro.java

Representa uma thread que simula um veículo.

Responsabilidades:

- Aguarda tempo aleatório até chegar na ponte
- Solicita entrada na ponte
- Simula travessia
- Sai da ponte

---

### Ponte.java (Monitor com Semáforos)

Classe principal de controle concorrente.

#### Variáveis importantes:

- `carrosNaPonte` → quantidade atual
- `sentidoAtual` → direção ativa
- `countNorte / countSul` → carros esperando
- `semaforo` → mutex (exclusão mútua)
- `norte / sul` → filas de espera

#### Estratégia utilizada:

1. Mutex (`Semaphore(1)`) protege variáveis compartilhadas.
2. Semáforos específicos bloqueiam carros que não podem entrar.
3. Quando a ponte esvazia:
   - prioridade para o sentido oposto (fairness).
4. Liberação controlada respeitando capacidade máxima.

---

### Sentido.java

Enum que define o estado:

```java
NORTE_SUL
SUL_NORTE
NENHUM
```

---

### Simulador.java

Classe principal (main).

Responsável por:

- Criar a ponte

- Gerar carros com sentido aleatório

- Iniciar as threads

---

### PoolConexoes.java (Exemplo adicional)

Implementa um exemplo clássico de semáforo:

- Pool com limite de conexões simultâneas.

- Demonstração prática do uso de Semaphore.acquire() e release().

---

### UsuarioDB.java

Thread que simula usuários acessando o pool de conexões.

---

## Lógica de Concorrência

### Exclusão mútua

Implementada com:
````
Semaphore semaforo = new Semaphore(1);
````
Garante que apenas uma thread modifique o estado da ponte por vez.

---

### Controle de capacidade

A entrada é permitida apenas se:
````
carrosNaPonte < CAPACIDADE_MAXIMA
````

---

### Controle de sentido

A entrada é permitida apenas se:
````
ponte vazia, OU

sentido do carro == sentido atual.
````

---

### Filas separadas

Semáforos:
- norte
- sul
  
Permitem bloquear e acordar threads conforme o sentido.

---

### Fairness

Quando a ponte esvazia:

- Prioriza o sentido oposto ao último fluxo.

- Evita starvation.

---

### Resultados Esperados

- Máximo de 3 carros na ponte.

- Nunca há sentidos opostos simultaneamente.

- Alternância justa entre sentidos.

- Sem deadlock.

- Sem starvation.
