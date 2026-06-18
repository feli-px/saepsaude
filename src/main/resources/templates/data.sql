insert into tb_usuarios (nome,email,nome_usuario,imagem,senha,createdAt,updatedAt) VALUES ("Lucas", 'lu.silva@senai.com.br', 'boltzman', 'imagem01.jpg', '12345', NOW(), NOW());

insert into tb_atividade (tipo_atividade,distancia_percorrida,duracao_atvidade,quantidade_calorias,createdAt,updatedAt,usuario_id) Values ('corrida', 5000, 30, 300, NOW(), NOW(), 1);