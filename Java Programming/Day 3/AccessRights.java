
public class AccessRights {
    public static void main(String[] args) {

        int code = 5;
        if((code & 1) != 0)
            System.out.print("View: Yes | ");
        else
            System.out.print("View: No | ");

        if((code & 2) != 0)
            System.out.print("Edit: Yes | ");
        else
            System.out.print("Edit: No |");

        if((code & 4) != 0)
            System.out.print("Delete: Yes");
        else
            System.out.print("Delete: No");
    }
}
