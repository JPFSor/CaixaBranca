# CaixaBranca

NOTAÇÂO DE GRAFO DE FLUXO
Nó - Descrição
1 - Início (verificarUsuario)
2 - conn = conectarBD() / Preparação SQL
3 - Início do try / Statement st = conn.createStatement();
4 - ResultSet rs = st.executeQuery(sql);
5 - Decisão (Ponto Predicativo): if (rs.next())
6 - Bloco do if (result = true; nome = ...;)
7 - Fim do try
8 - "catch (Exception e) {} (Qualquer erro nos nós 3, 4, 5, 6)"
9 - Fim (return result;)
O grafo resultante possui 9 nós e 11 arestas. Os nós predicativos (pontos de ramificação de fluxo) são o if (Nó 5) e os pontos de potencial exceção (Nós 3 e 4).

COMPLEXIDADE CICLOMÁTICA
Cálculo (Método Arestas/Nós):
E = N° Arestas - N = N° Vértices
V(G) = E - N + 2
V(G) = 11 - 9 + 2
V(G) = 4

Cálculo (Método Nós Predicados):
P = N° Nós predicados (Nesse caso 1 if e 2 pontos de excessão)
V(G) = P + 1
V(G) = 3 + 1
V(G) = 4

CAMINHOS BÁSICOS
Caminho	- Condição (Nó 5: if (rs.next()))	- Objetivo de Teste
Caminho 1	- Ignorado - Falha de Conexão/Statement: Ocorre exceção antes da execução da query (ex: conn é null).
Caminho 2	- Ignorado	- Falha na Execução SQL: Ocorre exceção durante a execução da query (ex: SQL Inválida).
Caminho 3	- Verdadeiro (T)	- Sucesso no Login: O usuário é encontrado no banco de dados.
Caminho 4	- Falso (F)	- Falha de Credencial: O usuário não é encontrado no banco de dados (Query retorna 0 linhas).
