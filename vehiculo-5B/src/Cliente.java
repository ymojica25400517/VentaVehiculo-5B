/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yahir
 */
public class Cliente {
    
    private String rs;
    private String rfc;
    private String email;

    public Cliente(String rc, String rfc, String email) {
        this.rs = rc;
        this.rfc = rfc;
        this.email = email;
        
    }
    @Override
    public String toString(){
        return "RS:" + this.rs + "\nRFC:"+ this.rfc + "\nEmail" + this.email;
    }
   
        
    
}
