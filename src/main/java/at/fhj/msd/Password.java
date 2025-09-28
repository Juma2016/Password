package at.fhj.msd;

import java.util.ArrayList;

public class Password {
    private String pw ;

    public Password(){}

    public Password(String pw){
        if(pw==null||pw.isBlank())
            throw new IllegalArgumentException();
        this.pw=pw;
    }
    
    public boolean addPassword(String pw){
        ArrayList<String> passwordList=new ArrayList<>();

        passwordList.add("MARIO");
        passwordList.add("JUKA");
        passwordList.add("BELLE");
        passwordList.add("JOLIE");
        pw =pw.toUpperCase();
       for (int i=0;i<passwordList.size();i++){
            if(passwordList.get(i).equals(pw))
                return true;
       }
       
            return false;

        }

    public String getPw() {
        return pw;
    }

    public void setPw(String pw) {
        if(pw==null||pw.isBlank())
            throw new IllegalArgumentException();
        this.pw = pw;
    }
    }

