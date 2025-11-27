/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import SDDI4.Client;
import SDDI4.ClientFacade;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;

/**
 *
 * @author HP 1030 G7
 */
@Named(value = "beaClient")
@SessionScoped
public class beaClient implements Serializable {

    @EJB
    private ClientFacade obj;
    private Client p;

    
    public beaClient() {
    }
    
    @PostConstruct
    public void init(){
        p = new Client();
        p.setCr(0.0);
        p.setDb(0.0);
    }
    

    public ClientFacade getObj() {
        return obj;
    }

    public void setObj(ClientFacade obj) {
        this.obj = obj;
    }

    public Client getP() {
        return p;
    }

    public void setP(Client p) {
        this.p = p;
    }
    
    

    
    
    public List<Client>findAll()
    {
        return this.obj.findAll();


    }

    public String ajout()
    {
        this.obj.create(p);
        init();
        return "index";
    }
    
    public String prepareCreate(){
        init();
        return "create";
    }
    
    public String prepareUpdate(Client c) {
        p = c;
        return "edit";
    }

    public String update() {
        obj.edit(p);
        return "index";
    }

    public String delete(Client c) {
        obj.remove(c);
        return "index";
    }
}
