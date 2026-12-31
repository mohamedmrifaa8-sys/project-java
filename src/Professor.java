public class Professor implements Comparable<Professor>{
    private String name;
    private String email;
    private String branchName;

    public Professor() {
    }

    public Professor(String name, String email, String branchName) {
        this.name = name;
        this.email = email;
        this.branchName = branchName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
    public String toString(){
        return "The name is"+name+"The email is "+email+
                "the branchName is"+branchName;
    }
    public boolean equals(Object obj){
        if( obj instanceof Professor) {
            Professor p = (Professor) obj;
            return email.equals(p.email);
        }
        else{
            return false;
        }

        }

    public int compareTo(Professor p) {
        return email.compareTo(p.email);
    }
}

