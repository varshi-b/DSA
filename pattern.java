public class pattern{
    public static void patter1(int n) {
        for(int i=1;i<n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        
    }
     public static void patter2(int n) {

        for(int i=1;i<n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
        
    }
     public static void patter3(int n) {
        for(int i=1;i<=n;i++){
            for(int j=0;j<n-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
     public static void patter4(int n) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j+ " ");
            }
            System.out.println();
        }
        
    }
     public static void patter5(int n) {
        for(int i=0;i<=n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            for(int j=0;j<n-i-1;j++){
                System.out.print( " ");
            }

            System.out.println();
        }
        
    }
     public static void patter6(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print( " ");
            }

            System.out.println();
        }
        
    }
     public static void patter7(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print( " ");
            }

            System.out.println();
        }
        
    }
     public static void patter8(int n) {
        for(int i=0;i<2*n-1;i++){
            int stars;
            if(i<n){
                stars=i+1;
            }
            else{
                stars=2 * n-1-i;
            }
            for(int j=0;j<stars;j++){
                System.out.print("*");
            }
        
        System.out.println();
    }
     }
      public static void patter9(int n) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
        System.out.println();
    }
     }
      public static void patter10(int n) {
        int num = 1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
             System.out.print(num + " ");
             num =num + 1;
            }
        System.out.println();
     }
    }
     public static void patter11(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                 char chatToprint = (char)('A' + j);
                 System.out.print( chatToprint + " ");
            }
            System.out.println();
        }
    }
     public static void patter12(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                 char chatToprint = (char)('A' + i);
                 System.out.print( chatToprint + " ");
            }
            System.out.println();
        }
    }
    public static void patter13(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
                char ch ='A' ; 
                int breakpoint =(2*i+1)/2;
                for(int j=0;j<2*i+1;j++){
                System.out.print(ch);
                if(j<breakpoint) {
                    ch++;
                }else{ch--;} 
            }
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void patter14(int n) {
        for(int i=0;i<n;i++){
            char ch =(char)('E'-i);
            for(char j=0;j<=i;j++){
                System.out.print(ch+" ");
                ch++;
            }

            System.out.println();
        }
    }
    public static void patter15(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            for(int j=0;j<2*i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
            
            System.out.println();
        }
        for(int i=0;i<n;i++){
        for(int j=0;j<i+1;j++){
                System.out.print("*");
            }
            for(int j=0;j<2*(n-i-1);j++){
                System.out.print(" ");
            }
            for(int j=0;j<i+1;j++){
                System.out.print("*");
            }
            System.out.println();
    }
}
    public static void patter16(int n) {
          for (int i = 0; i < 2 * n - 1; i++) {
            int stars;
            if (i < n) {
                stars = i + 1;
                } else {
                    stars = 2 * n - 1 - i;
                }
                for (int j = 0; j < stars; j++) {
                    System.out.print("*");
        }
        int spaces = 2 * (n - stars); 
        for (int j = 0; j < spaces; j++) {
            System.out.print(" ");
        }
        for (int j = 0; j < stars; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
 public static void patter17(int n) {
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(i==0||j==0||i==n-1||j==n-1){
            System.out.print("*");
        }
        else{
            System.out.print(" ");
        }
    }
    System.out.println();
 }
}
public static void patter18(int n) {
      for(int i=0;i<2*n-1;i++){
        for(int j=0;j<2*n-1;j++){
            int top =i;
            int left=j;
            int right=(2*n-2)-j;
            int down=(2*n-2)-i;
            System.out.print(n-Math.min(Math.min(top,down),Math.min(left,right)));
        }
        System.out.println();
      }
}



public static void main(String[] args) {
       int n=5;
       patter1(n); 
    }
       
}
