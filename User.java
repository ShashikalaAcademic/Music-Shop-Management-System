/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author Shashikala
 */
public class User {
      private int id;
    private String name;
    private String password;
    private int   type;

    
    public User(int id, String name, String password,int type) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

     public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
    
}
