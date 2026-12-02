SET @tabelas_vazias = (
    NOT EXISTS (SELECT 1 FROM departamento)
    AND NOT EXISTS (SELECT 1 FROM funcionario)
);

INSERT INTO departamento (nm_departamento)
SELECT 'Recursos Humanos'
WHERE @tabelas_vazias;

INSERT INTO departamento (nm_departamento)
SELECT 'Tecnologia da Informação'
WHERE @tabelas_vazias;

INSERT INTO funcionario (
    nome, cpf, email, senha, data_nascimento, salario, url_imagem,
    role, estado, cidade, bairro, logradouro, numero,
    cep, id_departamento, criado_por
)
SELECT
    'Henrique', '11111111111', 'henrique@email.com', 'senha',
    '2001-11-10', 1000, 'https://media.licdn.com/dms/image/v2/D4D03AQFcYa7z_uwdwg/profile-displayphoto-shrink_400_400/profile-displayphoto-shrink_400_400/0/1709322596088?e=1798070400&v=beta&t=AmmxgEMHtV0kqOizZps9FR8zb0Kyuqy0Pe_0S44iuE0' , 'GERENTE', 'SC', 'Blumenau',
    'Viktor Konder', 'Rua São Paulo', '11147', '89012001',
    1, NULL
WHERE @tabelas_vazias;

INSERT INTO funcionario (
    nome, cpf, email, senha, data_nascimento, salario, url_imagem,
    role, estado, cidade, bairro, logradouro, numero,
    cep, id_departamento, criado_por
)
SELECT
    'Ana', '22222222222', 'ana@email.com', 'senha',
    '1995-05-20', 2000, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ2cuMNc4Cco6QslFdsxBJmifaI0JT3HdRpRfWdEM7RXbcezWBdSlD72La6&s=10', 'FUNCIONARIO', 'SC', 'Florianópolis',
    'Centro', 'Rua das Flores', '2020', '88015000',
    2, 1
WHERE @tabelas_vazias;