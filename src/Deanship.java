import java.io.*;
import java.util.HashMap;
import java.util.*;
import java.util.TreeMap;

public class Deanship {
    private String deanshipName;
    private Map<String,Professor>gcc =new TreeMap<>();
    public Deanship(String deanshipName){
        this.deanshipName=deanshipName;
        this.gcc=new TreeMap<>();

    }
    public void addGCC(String C,Professor P){
        gcc.put(C,P);
    }
    public int branchFrequency(String branchName) {
        int count = 0;
        for (String C : gcc.keySet()) {
            Professor p = gcc.get(C);
            if (p.getBranchName().equals(branchName))
                count++;}
        return count;
    }
    public void saveIntoFile(String FileName){
        try{
            File F=new File(FileName);
            PrintWriter W=new PrintWriter(FileName);
            W.println(deanshipName);
            for(String C: gcc.keySet()) {
                W.println(C + " : " + gcc.get(C));
            }
            W.close();}
        catch (Exception e){
            System.out.println(e);
            }
        }
    }


