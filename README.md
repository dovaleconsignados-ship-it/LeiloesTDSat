# LeiloesTDSat – Sistema de Leilões

## Sobre o projeto

O **LeiloesTDSat** é um sistema desktop desenvolvido em Java para informatizar as rotinas de uma casa de leilões. Com ele, é possível:

- **Cadastrar produtos** que serão leiloados, informando nome e valor (tela `cadastroVIEW`);
- **Listar os produtos** cadastrados e acompanhar a situação de cada um, como "A Venda" ou "Vendido" (tela `listagemVIEW`).

Os dados ficam guardados no banco de dados MySQL `uc11`, na tabela `produtos` (id, nome, valor e status). O acesso ao banco é feito pelas classes `conectaDAO` (conexão), `ProdutosDAO` (operações no banco) e `ProdutosDTO` (dados do produto).

## Tecnologias utilizadas

- **Java**: linguagem de programação da aplicação
- **Java Swing**: interface gráfica
- **MySQL / MariaDB**: banco de dados
- **JDBC (MySQL Connector/J)**: conexão entre a aplicação e o banco de dados
- **NetBeans**: ambiente de desenvolvimento (IDE)
- **Git e GitHub**: controle de versão e repositório remoto

## Como executar

1. Clone o repositório:
   git clone https://github.com/dovaleconsignados-ship-it/LeiloesTDSat.git
2. Importe o arquivo `uc11.sql` no MySQL (por exemplo, pelo MySQL Workbench).
3. Confira usuário e senha do banco na classe `conectaDAO`.
4. Abra o projeto no NetBeans e execute.

## Autora

Mariéllen Ramos Teixeira