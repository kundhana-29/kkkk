import java.util.*;
class A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()){
            sc.close();
            return;
        }
        double cap=sc.nextDouble();
        double wat=sc.nextDouble();
        int dur=sc.nextInt();
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[][] in=new int[n][dur+1];
        for(int i=0;i<n;i++){
            int init=sc.nextInt();
            int ch=sc.nextInt();
            int[] tmp=new int[dur+1];
            boolean[] vis=new boolean[dur+1];
            for(int c=0;c<ch;c++){
                int t=sc.nextInt();
                int r=sc.nextInt();
                if(t>=0&&t<=dur){
                    tmp[t]=r;
                    vis[t]=true;
                }
            }
            int cur=init;
            for(int t=0;t<=dur;t++){
                if(vis[t]){
                    cur=tmp[t];
                }
                in[i][t]=cur;
            }
        }
        int[][] out=new int[m][dur+1];
        for(int j=0;j<m;j++){
            int init=sc.nextInt();
            int ch=sc.nextInt();
            int[] tmp=new int[dur+1];
            boolean[] vis=new boolean[dur+1];
            for(int c=0;c<ch;c++){
                int t=sc.nextInt();
                int r=sc.nextInt();
                if(t>=0&&t<=dur){
                    tmp[t]=r;
                    vis[t]=true;
                }
            }
            int cur=init;
            for(int t=0;t<=dur;t++){
                if(vis[t]){
                    cur=tmp[t];
                }
                out[j][t]=cur;
            }
        }
        double emp=-1;
        double full=(wat>=cap)?0:-1;
        double ovf=0.0;
        double eps=1e-9;
        for(int t=0;t<dur;t++){
            double tin=0;
            for(int i=0;i<n;i++){
                tin+=in[i][t];
            }
            double tout=0;
            for(int j=0;j<m;j++){
                tout+=out[j][t];
            }
            double net=tin-tout;
            if(net>0){
                if(wat>=cap-eps){
                    ovf+=net;
                }else if(wat+net>=cap-eps){
                    double tf=(cap-wat)/net;
                    if(full<0){
                        full=t+tf;
                    }
                    double rem=1.0-tf;
                    ovf+=net*rem;
                    wat=cap;
                }else{
                    wat+=net;
                }
            }else if(net<0){
                double drp=-net;
                if(wat<=eps){
                    wat=0;
                }else if(wat-drp<=eps){
                    double te=wat/drp;
                    if(emp<0){
                        emp=t+te;
                    }
                    wat=0;
                }else{
                    wat-=drp;
                }
            }
        }
        long ans1=(emp<0)?-1:(long)Math.ceil(emp-eps);
        long ans2=(full<0)?-1:(long)Math.ceil(full-eps);
        long ans3=(ovf<=eps)?0:(long)Math.ceil(ovf-eps);
        System.out.println(ans1);
        System.out.println(ans2);
        System.out.print(ans3);
        sc.close();
    }
}