package br.com.fiap.dao;

import br.com.fiap.to.MegafarmaTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MegafarmaDAO {

    public MegafarmaTO save(MegafarmaTO megafarma){

        String sql = "insert into pessoas (nome, sobrenome, idade, email) values (?,?,?,?)";
        try(PreparedStatement ps = ConnectionFactory.abrirConexao().prepareStatement(sql)){

            ps.setString(1, megafarma.getNome());
            ps.setString(2, megafarma.getSobrenome());
            ps.setInt(3, megafarma.getIdade());
            ps.setString(4, megafarma.getEmail());

            if(ps.executeUpdate() > 0){
                return megafarma;

            } else {
                return null;
            }
        } catch (SQLException e){
            System.out.println("Erro para salvar os dados: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public ArrayList<MegafarmaTO> findAll(){
        ArrayList<MegafarmaTO> megafarmas = new ArrayList<MegafarmaTO>();
        String sql = "select * from pessoas order by id";
        try(PreparedStatement ps = ConnectionFactory.abrirConexao().prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            if(rs != null){
                while(rs.next()){
                    MegafarmaTO megafarma = new MegafarmaTO();
                    megafarma.setId(rs.getInt("id"));
                    megafarma.setNome(rs.getString("nome"));
                    megafarma.setSobrenome(rs.getString("sobrenome"));
                    megafarma.setIdade(rs.getInt("idade"));
                    megafarma.setEmail(rs.getString("email"));
                    megafarmas.add(megafarma);

                }
            } else {
                return null;
            }
        } catch (SQLException e){
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return megafarmas;

    }

    public MegafarmaTO acharPorId(int id){
        MegafarmaTO megafarma = new MegafarmaTO();
        String sql = "select * from pessoas where id =?";
        try(PreparedStatement ps = ConnectionFactory.abrirConexao().prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                megafarma.setId(rs.getInt("id"));
                megafarma.setNome(rs.getString("nome"));
                megafarma.setSobrenome(rs.getString("sobrenome"));
                megafarma.setIdade(rs.getInt("idade"));
                megafarma.setEmail(rs.getString("email"));

            } else {
                return null;
            }
        } catch (SQLException e){
            System.out.println("Erro ao tentar achar por id: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return megafarma;
    }

    public boolean deletar(int id){
        String sql = "delete from pessoas where id = ?";
        try(PreparedStatement ps = ConnectionFactory.abrirConexao().prepareStatement(sql)){
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        }catch (SQLException e){
            System.out.println("Erro ao tentar desmarcar consulta! " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public MegafarmaTO atualizar(MegafarmaTO megafarma){
        String sql = "update pessoas set nome=?, sobrenome=?, idade=?, email=? where id =?";
        try(PreparedStatement ps = ConnectionFactory.abrirConexao().prepareStatement(sql)){

            ps.setString(1, megafarma.getNome() );
            ps.setString(2, megafarma.getSobrenome() );
            ps.setInt(3, megafarma.getIdade());
            ps.setString(4, megafarma.getEmail());
            ps.setInt(5, megafarma.getId());

            if(ps.executeUpdate() > 0 ){
                return megafarma;
            } else {
                return null;
            }

        }catch (SQLException e ){
            System.out.println("Erro ao tentar atualizar consulta! " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }


}
