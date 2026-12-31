public class Test {
    public static void main(String[]args){
        Deanship itDeanship=new Deanship("IT deanship");
        Professor p1=new Professor("Ahmed","ahmad.com","HR");
        Professor p2=new Professor("Mohamed","MO.com","IT");
        itDeanship.addGCC("M251",p1);
        itDeanship.addGCC("M296",p2);
        System.out.println(itDeanship.branchFrequency("IT"));
        itDeanship.saveIntoFile("src/file.txt");

    }
}
