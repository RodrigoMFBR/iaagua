-- Criação da Tabela Produto
CREATE TABLE IF NOT EXISTS produto (
    cod_produto INT PRIMARY KEY NOT NULL,
    nome_produto VARCHAR(60) NOT NULL,
    qtd_em_estoque INT NOT NULL,
    preco_unitario DECIMAL(10, 2) NOT NULL
);

-- Criação da Tabela Venda 
-- (Nota: Chave primária composta por NroDaVenda e codigoProduto)
CREATE TABLE IF NOT EXISTS venda (
    nro_da_venda INT NOT NULL,
    codigo_produto INT NOT NULL,
    qtde_vendida INT NOT NULL,
    nro_telefone_cliente VARCHAR(50) NOT NULL,
    PRIMARY KEY (nro_da_venda, codigo_produto),
    CONSTRAINT fk_produto FOREIGN KEY (codigo_produto) REFERENCES produto(cod_produto)
);