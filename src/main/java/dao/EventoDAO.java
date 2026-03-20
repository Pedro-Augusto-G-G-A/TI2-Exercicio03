package dao;

import model.Evento;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;


public class EventoDAO extends DAO {	
	public EventoDAO() {
		super();
		conectar();
	}
	
	
	public void finalize() {
		close();
	}
	
	
	public boolean insert(Evento evento) {
	    boolean status = false;
	    try {
	        String sql = "INSERT INTO evento (nome, preco, descricao, dataInicio, dataFim) "
	                   + "VALUES (?, ?, ?, ?, ?)";
	        PreparedStatement st = conexao.prepareStatement(sql);
	        st.setString(1, evento.getNome());
	        st.setFloat(2, evento.getPreco());
	        st.setString(3, evento.getDescricao());
	        st.setTimestamp(4, Timestamp.valueOf(evento.getDataInicio()));
	        st.setDate(5, Date.valueOf(evento.getDataFim()));
	        
	        st.executeUpdate();
	        st.close();
	        status = true;
	    } catch (SQLException u) {  
	        throw new RuntimeException(u);
	    }
	    return status;
	}

	
	public Evento get(int id) {
	    Evento evento = null;
	    try {
	        String sql = "SELECT * FROM evento WHERE id = ?";
	        PreparedStatement st = conexao.prepareStatement(sql);
	        st.setInt(1, id);
	        ResultSet rs = st.executeQuery();
	        
	        if(rs.next()) {            
	            evento = new Evento(rs.getInt("id"), rs.getString("nome"), (float)rs.getDouble("preco"), 
	                               rs.getString("descricao"), 
	                               rs.getTimestamp("dataInicio").toLocalDateTime(),
	                               rs.getDate("dataFim").toLocalDate());
	        }
	        st.close();
	    } catch (Exception e) {
	        System.err.println(e.getMessage());
	    }
	    return evento;
	}
	
	
	public List<Evento> get() {
		return get("");
	}

	
	public List<Evento> getOrderByID() {
		return get("id");		
	}
	
	
	public List<Evento> getOrderByNome() {
		return get("nome");		
	}
	
	
	public List<Evento> getOrderByPreco() {
		return get("preco");		
	}
	
	
	private List<Evento> get(String orderBy) {
		List<Evento> eventos = new ArrayList<Evento>();
		
		try {
			Statement st = conexao.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			String sql = "SELECT * FROM evento" + ((orderBy.trim().length() == 0) ? "" : (" ORDER BY " + orderBy));
			ResultSet rs = st.executeQuery(sql);	           
	        while(rs.next()) {	            	
	        	Evento p = new Evento(rs.getInt("id"), rs.getString("nome"), (float)rs.getDouble("preco"), 
	        			                rs.getString("descricao"),
	        			                rs.getTimestamp("dataInicio").toLocalDateTime(),
	        			                rs.getDate("dataFim").toLocalDate());
	            eventos.add(p);
	        }
	        st.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return eventos;
	}
	
	
	public boolean update(Evento evento) {
	    boolean status = false;
	    try {  
	        String sql = "UPDATE evento SET nome = ?, preco = ?, descricao = ?, "
	                   + "dataInicio = ?, dataFim = ? WHERE id = ?";
	        PreparedStatement st = conexao.prepareStatement(sql);
	        st.setString(1, evento.getNome());
	        st.setFloat(2, evento.getPreco());
	        st.setString(3, evento.getDescricao());
	        st.setTimestamp(4, Timestamp.valueOf(evento.getDataInicio()));
	        st.setDate(5, Date.valueOf(evento.getDataFim()));
	        st.setInt(6, evento.getID());
	        
	        st.executeUpdate();
	        st.close();
	        status = true;
	    } catch (SQLException u) {  
	        throw new RuntimeException(u);
	    }
	    return status;
	}
	
	
	public boolean delete(int id) {
	    boolean status = false;
	    try {  
	        String sql = "DELETE FROM evento WHERE id = ?";
	        PreparedStatement st = conexao.prepareStatement(sql);
	        st.setInt(1, id);
	        st.executeUpdate();
	        st.close();
	        status = true;
	    } catch (SQLException u) {  
	        throw new RuntimeException(u);
	    }
	    return status;
	}
}