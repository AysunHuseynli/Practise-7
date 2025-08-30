//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    /* 1.    **********
             **********
             **********
             **********
             **********
     */
        for(int j=0;j<5;j++) {
            for(int i=0;i<10;i++) {
                System.out.print("*");
            }
            System.out.println("");
        }
  /* 2. *
        **
        ***
        ****
        *****
        ******
        ********
   */
  for(int i=0;i<8;i++) {
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }


    }
}