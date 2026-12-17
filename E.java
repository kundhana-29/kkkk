import java.util.Scanner;
class E{
    static char mirror(char ch){
        switch(ch){
            case 'b':return 'd';
            case 'd':return 'b';
            case 'p':return 'q';
            case 'q':return 'p';
            case 'P':return 'q';
            case 'A':case 'H':case 'I':case 'M':case 'O':
            case 'T':case 'U':case 'V':case 'W':case 'X':
            case 'Y':case 'o':case 'v':case 'w':case 'x':
                return ch;
            default:
                return '#';
        }
    }
    static char water(char ch){
        switch(ch){
            case 'b':return 'P';
            case 'P':return 'b';
            case 'd':return 'q';
            case 'q':return 'd';
            case 'M':return 'W';
            case 'W':return 'M';
            case 'p':return 'b';
            case 'B':case 'C':case 'D':case 'E':case 'H':
            case 'I':case 'K':case 'O':case 'X':case 'c':
            case 'o':case 'x':
                return ch;
            default:
                return '#';
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()){
            sc.close();
            return;
        }
        int r=sc.nextInt();
        int c=sc.nextInt();
        char[][] mat=new char[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                int val=sc.nextInt();
                mat[i][j]=(char)val;
            }
        }
        String ops=sc.next().toUpperCase();
        int len=ops.length();
        long score=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                char cur=mat[i][j];
                int st=(i+j)%len;
                boolean bad=false;
                for(int k=0;k<len;k++){
                    int idx=(st+k)%len;
                    char op=ops.charAt(idx);
                    if(op=='M'){
                        cur=mirror(cur);
                    }else if(op=='W'){
                        cur=water(cur);
                    }
                    if(cur=='#'){
                        bad=true;
                        break;
                    }
                }
                if(!bad){
                    score+=(int)cur;
                }
            }
        }
        System.out.print(score);
        sc.close();
    }
}