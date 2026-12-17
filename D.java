import java.util.*;
class D{
    static class state{
        int rod,dir,ex,ey,estr,dist;
        state(int rod,int dir,int ex,int ey,int estr,int dist){
            this.rod=rod;
            this.dir=dir;
            this.ex=ex;
            this.ey=ey;
            this.estr=estr;
            this.dist=dist;
        }
    }
    static int[] rot(int x,int y,int nx,int ny,int sx,int sy,int mode){
        int dx=2*x-(nx+sx);
        int dy=2*y-(ny+sy);
        int rx=dx,ry=dy;
        if(mode==1){
            rx=dy;
            ry=-dx;
        }else if(mode==2){
            rx=-dy;
            ry=dx;
        }else if(mode==3){
            rx=-dx;
            ry=-dy;
        }
        int fx=(nx+sx)+rx;
        int fy=(ny+sy)+ry;
        if(fx%2!=0||fy%2!=0){
            return null;
        }
        return new int[]{fx/2,fy/2};
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()){
            sc.close();
            return;
        }
        int sx=sc.nextInt();
        int sy=sc.nextInt();
        int dx=sc.nextInt();
        int dy=sc.nextInt();
        int n=sc.nextInt();
        int req=sc.nextInt();
        int[] nx=new int[n];
        int[] ny=new int[n];
        int[] qx=new int[n];
        int[] qy=new int[n];
        int[] steps=new int[n];
        int[] nstr=new int[n];
        int[] sstr=new int[n];
        for(int i=0;i<n;i++){
            nx[i]=sc.nextInt();
            ny[i]=sc.nextInt();
            qx[i]=sc.nextInt();
            qy[i]=sc.nextInt();
            steps[i]=sc.nextInt();
            nstr[i]=sc.nextInt();
            sstr[i]=sc.nextInt();
        }
        if(sx==dx&&sy==dy){
            System.out.print(0);
            sc.close();
            return;
        }
        List<List<int[]>> valid=new ArrayList<>();
        for(int i=0;i<n;i++){
            List<int[]> list=new ArrayList<>();
            int maxm=(steps[i]==0)?0:(steps[i]==1?2:3);
            for(int m=0;m<=maxm;m++){
                int[] np=rot(nx[i],ny[i],nx[i],ny[i],qx[i],qy[i],m);
                int[] sp=rot(qx[i],qy[i],nx[i],ny[i],qx[i],qy[i],m);
                if(np!=null&&sp!=null){
                    list.add(new int[]{np[0],np[1],sp[0],sp[1]});
                }
            }
            valid.add(list);
        }
        Queue<state> q=new ArrayDeque<>();
        Set<String> vis=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int[] p:valid.get(i)){
                if(p[0]==sx&&p[1]==sy){
                    if(p[2]==dx&&p[3]==dy){
                        System.out.print(1);
                        sc.close();
                        return;
                    }
                    String key=i+"|0|"+p[2]+"|"+p[3];
                    if(vis.add(key)){
                        q.add(new state(i,0,p[2],p[3],sstr[i],1));
                    }
                }
                if(p[2]==sx&&p[3]==sy){
                    if(p[0]==dx&&p[1]==dy){
                        System.out.print(1);
                        sc.close();
                        return;
                    }
                    String key=i+"|1|"+p[0]+"|"+p[1];
                    if(vis.add(key)){
                        q.add(new state(i,1,p[0],p[1],nstr[i],1));
                    }
                }
            }
        }
        while(!q.isEmpty()){
            state cur=q.poll();
            for(int i=0;i<n;i++){
                if(i==cur.rod){
                    continue;
                }
                for(int[] p:valid.get(i)){
                    if(cur.dir==0){
                        if(p[0]==cur.ex&&p[1]==cur.ey&&cur.estr+nstr[i]>=req){
                            if(p[2]==dx&&p[3]==dy){
                                System.out.print(cur.dist+1);
                                sc.close();
                                return;
                            }
                            String key=i+"|0|"+p[2]+"|"+p[3];
                            if(vis.add(key)){
                                q.add(new state(i,0,p[2],p[3],sstr[i],cur.dist+1));
                            }
                        }
                    }else{
                        if(p[2]==cur.ex&&p[3]==cur.ey&&cur.estr+sstr[i]>=req){
                            if(p[0]==dx&&p[1]==dy){
                                System.out.print(cur.dist+1);
                                sc.close();
                                return;
                            }
                            String key=i+"|1|"+p[0]+"|"+p[1];
                            if(vis.add(key)){
                                q.add(new state(i,1,p[0],p[1],nstr[i],cur.dist+1));
                            }
                        }
                    }
                }
            }
        }
        System.out.print(-1);
        sc.close();
    }
}