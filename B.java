import java.util.*;
class B{
    static class edge{
        int to,init,k;
        int[] ct,cw;
        edge(int to,int init,int k){
            this.to=to;
            this.init=init;
            this.k=k;
            this.ct=new int[k];
            this.cw=new int[k];
        }
        int getw(int t){
            int w=init;
            for(int i=0;i<k;i++){
                if(ct[i]<=t){
                    w=cw[i];
                }else{
                    break;
                }
            }
            return w;
        }
    }
    static class state implements Comparable<state>{
        int u,t;
        List<Integer> path;
        state(int u,int t,List<Integer> path){
            this.u=u;
            this.t=t;
            this.path=path;
        }
        public int compareTo(state o){
            if(this.t!=o.t){
                return this.t-o.t;
            }
            if(this.path.size()!=o.path.size()){
                return this.path.size()-o.path.size();
            }
            for(int i=0;i<this.path.size();i++){
                int a=this.path.get(i);
                int b=o.path.get(i);
                if(a!=b){
                    return a-b;
                }
            }
            return 0;
        }
    }
    static boolean better(int t1,List<Integer> p1,int t2,List<Integer> p2){
        if(t1!=t2){
            return t1<t2;
        }
        if(p1.size()!=p2.size()){
            return p1.size()<p2.size();
        }
        for(int i=0;i<p1.size();i++){
            int a=p1.get(i);
            int b=p2.get(i);
            if(a!=b){
                return a<b;
            }
        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()){
            sc.close();
            return;
        }
        int n=sc.nextInt();
        int m=sc.nextInt();
        List<List<edge>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            int init=sc.nextInt();
            int k=sc.nextInt();
            edge e1=new edge(v,init,k);
            edge e2=new edge(u,init,k);
            for(int j=0;j<k;j++){
                int ct=sc.nextInt();
                int cw=sc.nextInt();
                e1.ct[j]=ct;
                e1.cw[j]=cw;
                e2.ct[j]=ct;
                e2.cw[j]=cw;
            }
            adj.get(u).add(e1);
            adj.get(v).add(e2);
        }
        int s=sc.nextInt();
        int d=sc.nextInt();
        if(s==d){
            System.out.println(0);
            System.out.println(s);
            System.out.print(1);
            sc.close();
            return;
        }
        int[] bestt=new int[n+1];
        Arrays.fill(bestt,Integer.MAX_VALUE);
        List<List<Integer>> bestp=new ArrayList<>();
        for(int i=0;i<=n;i++){
            bestp.add(null);
        }
        PriorityQueue<state> pq=new PriorityQueue<>();
        List<Integer> sp=new ArrayList<>();
        sp.add(s);
        bestt[s]=0;
        bestp.set(s,sp);
        pq.add(new state(s,0,sp));
        while(!pq.isEmpty()){
            state cur=pq.poll();
            int u=cur.u;
            int t=cur.t;
            List<Integer> path=cur.path;
            if(bestp.get(u)!=null&&better(bestt[u],bestp.get(u),t,path)){
                continue;
            }
            for(edge e:adj.get(u)){
                int v=e.to;
                if(path.contains(v)){
                    continue;
                }
                int w0=e.getw(t);
                if(w0!=-1){
                    int nt=t+w0;
                    List<Integer> np=new ArrayList<>(path);
                    np.add(v);
                    if(bestp.get(v)==null||better(nt,np,bestt[v],bestp.get(v))){
                        bestt[v]=nt;
                        bestp.set(v,np);
                        pq.add(new state(v,nt,np));
                    }
                }
                for(int j=0;j<e.k;j++){
                    int ct=e.ct[j];
                    int cw=e.cw[j];
                    if(ct>t&&cw!=-1){
                        int nt=ct+cw;
                        List<Integer> np=new ArrayList<>(path);
                        np.add(v);
                        if(bestp.get(v)==null||better(nt,np,bestt[v],bestp.get(v))){
                            bestt[v]=nt;
                            bestp.set(v,np);
                            pq.add(new state(v,nt,np));
                        }
                    }
                }
            }
        }
        if(bestp.get(d)==null){
            System.out.print("NO ROUTE");
        }else{
            System.out.println(bestt[d]);
            List<Integer> ans=bestp.get(d);
            for(int i=0;i<ans.size();i++){
                if(i>0){
                    System.out.print(" ");
                }
                System.out.print(ans.get(i));
            }
            System.out.println();
            System.out.print(ans.size());
        }
        sc.close();
    }
}