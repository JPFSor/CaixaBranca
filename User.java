package login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

// PERGUNTA: O código foi devidamente documentado? 
// RESPOSTA: Não. Não há documentação JavaDoc para a classe, atributos ou métodos.

public class User {
    
    /**
     * Tenta estabelecer uma conexão com o banco de dados MySQL.
     * * @return Uma instância de Connection ou 'null' se a conexão falhar.
     */
    public Connection conectarBD() {
        Connection conn = null; // Variável 'conn' inicializada como null. Nomenclatura curta (PERGUNTA: Nomenclatura? Não é descritiva).
        try {
            // FALHA CRÍTICA 1: Erro de digitação no nome do Driver JDBC. 
            // O nome correto para o MySQL Connector/J moderno é geralmente "com.mysql.cj.jdbc.Driver".
            // Isso resultará em uma exceção ClassNotFoundException.
            Class.forName("com.mysql.Driver.Manager").newInstance();
            
            // String de conexão hardcoded, incluindo credenciais (lopes/123).
            String url = "jdbc:mysql://127.0.0.1/test?user=lopes&password=123";
            
            // Tenta obter a conexão. Se a linha Class.forName falhar, essa linha não será executada.
            conn = DriverManager.getConnection(url);
        } catch (Exception e) {
            // FALHA CRÍTICA 2: Tratamento de exceção inadequado.
            // O bloco 'catch' vazio (Exception e) {} mascara qualquer erro (de conexão, driver, etc.),
            // impossibilitando o diagnóstico e fazendo o método retornar 'null' silenciosamente.
        }
        return conn; // Se o try falhar, retorna 'null'.
    }

    /**
     * Variável pública para armazenar o nome do usuário encontrado.
     * Nomenclatura: Curta e em português.
     */
    public String nome = ""; 
    
    /**
     * Variável pública para armazenar o resultado da verificação.
     * Nomenclatura: Curta e não descritiva.
     */
    public boolean result = false;

    /**
     * Verifica as credenciais de login e senha no banco de dados.
     * * @param login Nome de usuário.
     * @param senha Senha do usuário.
     * @return 'true' se o usuário for encontrado, 'false' caso contrário.
     */
    public boolean verificarUsuario(String login, String senha) {
        String sql = "";
        Connection conn = conectarBD(); // Tenta obter a conexão. 'conn' pode ser 'null'.
        
        // FALHA CRÍTICA 3: Vulnerabilidade de INJEÇÃO DE SQL.
        // As variáveis 'login' e 'senha' são concatenadas diretamente na string SQL.
        // Um atacante pode usar caracteres como aspas simples (') para modificar a instrução SQL.
        sql += "select nome from usuários "; 
        sql += "where login = " + "'" + login + "'";
        sql += " and senha = " + "'" + senha + "';";
        
        // PERGUNTA: Existem legibilidade e organização no código?
        // RESPOSTA: A legibilidade é prejudicada pela concatenação SQL complexa e falta de tratamento de erros.
        
        try {
            // PERGUNTA: Todos os NullPointers foram tratados?
            // RESPOSTA: Não. Se 'conn' for 'null' (devido à falha em conectarBD), 
            // esta linha Statement st = conn.createStatement(); lançará um NullPointerException (NPE).
            // Embora o 'catch' genérico pegue o NPE, ele não é tratado de forma explícita e o erro é mascarado.
            Statement st = conn.createStatement(); 
            
            ResultSet rs = st.executeQuery(sql);
            
            if (rs.next()) {
                result = true;
                nome = rs.getString("nome");
            }
        } catch (Exception e) {
            // FALHA CRÍTICA 4: Tratamento de exceção inadequado.
            // O bloco 'catch' vazio mascara erros de SQL (SQLException) e o possível NullPointerException.
        }
        
        // PERGUNTA: As conexões utilizadas foram fechadas?
        // RESPOSTA: Não. As conexões 'Connection (conn)', 'Statement (st)' e 'ResultSet (rs)' não são fechadas 
        // explicitamente em um bloco 'finally' ou com 'try-with-resources'. 
        // Isso causa vazamento de recursos do banco de dados (memory leak).
        
        return result;
    }
}// fim da class