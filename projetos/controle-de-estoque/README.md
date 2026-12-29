# Controle de Estoque (Mercadinho)

Sistema em Java, no console, para controlar o estoque e as vendas de um mercadinho. Miniprojeto feito em dupla para a disciplina de Programação II, no curso de Sistemas de Informação da UPE.

## O que ele faz

- Cadastra produtos com nome, preço, validade e quantidade
- Lista o estoque e avisa quando restam 5 unidades ou menos
- Busca produtos pelo nome
- Registra vendas e desconta a quantidade do estoque
- Mostra o faturamento total das vendas

Os dados ficam em memória (`ArrayList`) e são perdidos ao encerrar o programa.

## Estrutura

| Classe | Responsabilidade |
| --- | --- |
| `Produto` | Dados do produto e verificação de estoque baixo |
| `Venda` | Produto, quantidade e valor de cada venda |
| `SistemaEstoque` | Menu e regras de uso no console |

## Como executar

Com o JDK instalado, dentro desta pasta:

```bash
javac -encoding UTF-8 -d bin src/module-info.java src/projeto/*.java
java -cp bin projeto.SistemaEstoque
```

No Eclipse, importe a pasta como projeto Java e execute `SistemaEstoque.java`.

## Uso de IA

O desenvolvimento teve apoio de IA generativa (Manus) em partes do código e na revisão, com ajustes manuais da dupla.
