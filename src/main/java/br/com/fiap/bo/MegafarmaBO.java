package br.com.fiap.bo;

import br.com.fiap.dao.MegafarmaDAO;
import br.com.fiap.to.MegafarmaTO;

import java.util.ArrayList;

public class MegafarmaBO {

    private MegafarmaDAO megafarmaDAO;

    public MegafarmaTO save(MegafarmaTO megafarma) {
        MegafarmaDAO megafarmaDAO = new MegafarmaDAO();
        return megafarmaDAO.save(megafarma);
    }

    public ArrayList<MegafarmaTO> findAll(){
         megafarmaDAO = new MegafarmaDAO();
        return megafarmaDAO.findAll();
    }

    public MegafarmaTO acharPorId(int id){
        megafarmaDAO = new MegafarmaDAO();
        return megafarmaDAO.acharPorId(id);

    }

    public boolean deletar(int id){
        megafarmaDAO = new MegafarmaDAO();
        return megafarmaDAO.deletar(id);

    }

    public MegafarmaTO atualizar(MegafarmaTO megafarma){
        megafarmaDAO = new MegafarmaDAO();
        return megafarmaDAO.atualizar(megafarma);

    }


}
