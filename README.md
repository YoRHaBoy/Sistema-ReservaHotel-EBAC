# Sistema de Reserva de Hotel

Este projeto é um sistema de gerenciamento de reservas para hotel, desenvolvido em Java com interface no terminal. O usuário interage por um menu e pode cadastrar, consultar e organizar reservas de hóspedes durante a execução do programa.

Cada reserva registra o nome do hóspede, o tipo de quarto (Standard, Deluxe ou Presidencial), a quantidade de diárias e o valor da diária. O sistema calcula automaticamente o valor total da estadia e permite até **10 reservas** ativas por sessão.

## Funcionalidades

**Nova reserva** — Cadastra um novo hóspede informando nome e tipo de quarto. É possível definir diárias e valor manualmente ou usar os valores padrão do sistema (1 diária e R$ 500,00 por diária). Antes de confirmar, o programa exibe o valor total e pede confirmação; a reserva pode ser cancelada nessa etapa.

**Listar reservas** — Exibe todas as reservas já cadastradas, com os dados resumidos de cada uma.

**Buscar por nome** — Localiza e mostra a reserva de um hóspede a partir do nome informado (busca sem diferenciar maiúsculas e minúsculas).

**Ordenar por diárias** — Reorganiza as reservas da maior para a menor quantidade de diárias e em seguida lista o resultado.

**Encerrar** — Finaliza o sistema e encerra o programa.
