interface Printable{
    void print();
}
interface Showable{
    void show();
}
class Document implements Printable,Showable{
    public void print(){
        System.out.println("Print the document");
    }
    public void show(){
        System.out.println("Show the document");
    }
}
public class Problem02_DocumentExample {
    public static void main(String[] args){
        Document d = new Document();
        d.print();
        d.show();
    }
}
