# Roteiro do vídeo (até 5 minutos) - João Victor - 26E4_1

Mostrar a tela do IntelliJ e a webcam. Falar com calma; o ensaio deve durar uns 4 minutos.

**0:00 - 0:30 | Abertura**
- Nome, disciplina e o que o sistema faz (acervo, membros, empréstimo, reserva, multa).

**0:30 - 1:30 | Modelo de classes (abrir diagrama-classes.png)**
- Biblioteca coordena as regras e guarda as listas.
- Livro tem Exemplares. Empréstimo liga Exemplar e Membro. Reserva liga Livro e Membro.
- Membro é abstrata, com Aluno, Professor e Funcionario (herança). getTipo() é o polimorfismo.
- Citar que o diagrama mudou duas vezes depois de comparar com o código (relatório, seção 5.2).

**1:30 - 3:30 | Programa rodando (SimuladorBiblioteca)**
1. Bibliotecário (2), opção 4: empréstimo da Ana (A100) do exemplar P001. Mostrar o prazo (dia 14).
2. Repetir com o Carlos (P200) no P001: negado, exemplar indisponível.
3. Ana pega P002 e P003. Tentar P004: limite de 3 atingido.
4. Membro (1), opção 2: reservar o livro 9780000000002 (único exemplar emprestado) com P200. Mostrar a reserva duplicada sendo negada.
5. Bibliotecário, opção 6: avançar 20 dias. Opção 5: devolver P001. Mostrar o atraso de 6 dias, a multa de R$ 3,00 e aplicar a multa.
6. Devolver P003 e mostrar o aviso de reserva pendente.
7. Digitar letras no menu e uma matrícula que não existe, para mostrar as exceções tratadas.

**3:30 - 4:40 | Código (mostrar no IntelliJ)**
- Membro.java e Aluno.java: herança e getTipo() sobrescrito.
- Biblioteca.java: ArrayList e o método realizarEmprestimo com os throws de BibliotecaException.
- SimuladorBiblioteca.java: try/catch nas ações.
- Dizer que o código foi derivado do diagrama e que o relatório de rastreabilidade liga cada classe ao seu arquivo.

**4:40 - 5:00 | Fechamento**
- Resumir o que foi entregue e o que fica para depois (banco de dados, Spring Boot, autenticação).
