import java.util.*;
class F{
    static class seg{
        double x1,y1,x2,y2;
        seg(double a,double b,double c,double d){x1=a;y1=b;x2=c;y2=d;}
    }
    static double eps=1e-6;
    static boolean eq(double a,double b){return Math.abs(a-b)<eps;}
    static boolean same(double a,double b,double c,double d){return eq(a,c)&&eq(b,d);}
    static double dist(double a,double b,double c,double d){return Math.hypot(a-c,b-d);}
    static boolean on(double x,double y,seg s){return eq(dist(x,y,s.x1,s.y1)+dist(x,y,s.x2,s.y2),dist(s.x1,s.y1,s.x2,s.y2));}
    static boolean onany(double x,double y,List<seg> l){for(seg s:l)if(on(x,y,s))return true;return false;}
    static boolean inpoly(double x,double y,List<seg> l){
        if(onany(x,y,l))return true;
        int c=0;
        for(seg s:l)if((s.y1>y)!=(s.y2>y)&&x<s.x1+(y-s.y1)*(s.x2-s.x1)/(s.y2-s.y1))c++;
        return c%2==1;
    }
    static List<seg> outer(List<seg> raw){
        List<double[]> pts=new ArrayList<>();
        for(seg s:raw){
            double[][] e={{s.x1,s.y1},{s.x2,s.y2}};
            for(double[] p:e){
                boolean f=false;
                for(double[] q:pts)if(same(p[0],p[1],q[0],q[1]))f=true;
                if(!f)pts.add(p);
            }
        }
        int V=pts.size();
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<V;i++)adj.add(new ArrayList<>());
        for(seg s:raw){
            List<Integer> onS=new ArrayList<>();
            for(int i=0;i<V;i++)if(on(pts.get(i)[0],pts.get(i)[1],s))onS.add(i);
            onS.sort((i,j)->Double.compare(dist(pts.get(i)[0],pts.get(i)[1],s.x1,s.y1),dist(pts.get(j)[0],pts.get(j)[1],s.x1,s.y1)));
            for(int i=0;i+1<onS.size();i++){
                int u=onS.get(i),v=onS.get(i+1);
                if(u!=v){adj.get(u).add(v);adj.get(v).add(u);}
            }
        }
        int st=0;
        for(int i=1;i<V;i++){
            if(pts.get(i)[1]<pts.get(st)[1]-eps||(eq(pts.get(i)[1],pts.get(st)[1])&&pts.get(i)[0]<pts.get(st)[0]-eps))st=i;
        }
        List<seg> res=new ArrayList<>();
        int cur=st,prevNode=-1;
        double prevAng=Math.PI;
        for(int step=0;step<V*4;step++){
            int nxt=-1;
            double best=1e9;
            for(int v:adj.get(cur)){
                if(v==prevNode&&adj.get(cur).size()>1)continue;
                double ang=Math.atan2(pts.get(v)[1]-pts.get(cur)[1],pts.get(v)[0]-pts.get(cur)[0]);
                double diff=ang-prevAng;
                while(diff<0)diff+=2*Math.PI;
                while(diff>=2*Math.PI)diff-=2*Math.PI;
                if(diff<best){best=diff;nxt=v;}
            }
            if(nxt==-1)break;
            res.add(new seg(pts.get(cur)[0],pts.get(cur)[1],pts.get(nxt)[0],pts.get(nxt)[1]));
            prevAng=Math.atan2(pts.get(cur)[1]-pts.get(nxt)[1],pts.get(cur)[0]-pts.get(nxt)[0]);
            prevNode=cur;
            cur=nxt;
            if(cur==st)break;
        }
        return res.isEmpty()?new ArrayList<>(raw):res;
    }
    static List<Double> splits(seg a,List<seg> l,boolean ends){
        List<Double> ts=new ArrayList<>(Arrays.asList(0.0,1.0));
        double dx=a.x2-a.x1,dy=a.y2-a.y1,len=Math.hypot(dx,dy);
        for(seg b:l){
            if(ends){
                if(on(b.x1,b.y1,a))ts.add(dist(b.x1,b.y1,a.x1,a.y1)/len);
                if(on(b.x2,b.y2,a))ts.add(dist(b.x2,b.y2,a.x1,a.y1)/len);
            }else{
                double d=(b.y2-b.y1)*dx-(b.x2-b.x1)*dy;
                if(Math.abs(d)>1e-9){
                    double u=((b.x2-b.x1)*(a.y1-b.y1)-(b.y2-b.y1)*(a.x1-b.x1))/d;
                    double v=(dx*(a.y1-b.y1)-dy*(a.x1-b.x1))/d;
                    if(u>=-1e-7&&u<=1+1e-7&&v>=-1e-7&&v<=1+1e-7)ts.add(Math.max(0,Math.min(1,u)));
                }
            }
        }
        Collections.sort(ts);
        return ts;
    }
    static boolean covered(seg s,List<seg> l){
        double dx=s.x2-s.x1,dy=s.y2-s.y1;
        if(Math.hypot(dx,dy)<eps)return true;
        List<Double> ts=splits(s,l,true);
        for(int i=0;i+1<ts.size();i++)if(ts.get(i+1)-ts.get(i)>1e-5){
            double m=(ts.get(i)+ts.get(i+1))/2;
            if(!onany(s.x1+m*dx,s.y1+m*dy,l))return false;
        }
        return true;
    }
    static boolean valid(List<seg> tb,List<seg> a,List<seg> oa,List<seg> ob){
        for(seg s:tb){
            double dx=s.x2-s.x1,dy=s.y2-s.y1;
            if(Math.hypot(dx,dy)>=eps){
                List<Double> ts=splits(s,oa,false);
                for(int i=0;i+1<ts.size();i++)if(ts.get(i+1)-ts.get(i)>1e-5){
                    double m=(ts.get(i)+ts.get(i+1))/2;
                    if(!inpoly(s.x1+m*dx,s.y1+m*dy,oa))return false;
                }
            }
            if(!covered(s,ob)&&!covered(s,a))return false;
        }
        for(seg s:a){
            double dx=s.x2-s.x1,dy=s.y2-s.y1;
            if(Math.hypot(dx,dy)<eps)continue;
            List<Double> ts=splits(s,tb,false);
            for(int i=0;i+1<ts.size();i++)if(ts.get(i+1)-ts.get(i)>1e-5){
                double m=(ts.get(i)+ts.get(i+1))/2,mx=s.x1+m*dx,my=s.y1+m*dy;
                if(!onany(mx,my,tb)&&inpoly(mx,my,ob))return false;
            }
        }
        return true;
    }
    static int cuts(List<seg> ob,List<seg> a,List<seg> oa){
        List<seg> c=new ArrayList<>();
        for(seg s:ob){
            double dx=s.x2-s.x1,dy=s.y2-s.y1,len=Math.hypot(dx,dy);
            if(len<eps)continue;
            double nx=-dy/len*1e-2,ny=dx/len*1e-2;
            List<Double> ts=splits(s,a,true);
            for(int i=0;i+1<ts.size();i++)if(ts.get(i+1)-ts.get(i)>1e-5){
                double t1=ts.get(i),t2=ts.get(i+1),m=(t1+t2)/2;
                double mx=s.x1+m*dx,my=s.y1+m*dy;
                double ox=inpoly(mx+nx,my+ny,ob)?mx-nx:mx+nx;
                double oy=inpoly(mx+nx,my+ny,ob)?my-ny:my+ny;
                if(inpoly(ox,oy,oa))c.add(new seg(s.x1+t1*dx,s.y1+t1*dy,s.x1+t2*dx,s.y1+t2*dy));
            }
        }
        int k=c.size(),comp=0;
        boolean[] vis=new boolean[k];
        for(int i=0;i<k;i++)if(!vis[i]){
            comp++;
            Queue<Integer> q=new ArrayDeque<>();
            q.add(i);vis[i]=true;
            while(!q.isEmpty()){
                seg u=c.get(q.poll());
                for(int v=0;v<k;v++)if(!vis[v]){
                    seg w=c.get(v);
                    boolean col=eq((u.x2-u.x1)*(w.y2-w.y1),(u.y2-u.y1)*(w.x2-w.x1))&&eq((u.x2-u.x1)*(w.y1-u.y1),(u.y2-u.y1)*(w.x1-u.x1));
                    boolean tch=same(u.x1,u.y1,w.x1,w.y1)||same(u.x1,u.y1,w.x2,w.y2)||same(u.x2,u.y2,w.x1,w.y1)||same(u.x2,u.y2,w.x2,w.y2);
                    if(col&&tch){vis[v]=true;q.add(v);}
                }
            }
        }
        return comp;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()){sc.close();return;}
        int n=sc.nextInt();
        List<seg> a=new ArrayList<>();
        for(int i=0;i<n;i++)a.add(new seg(sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble()));
        int m=sc.nextInt();
        List<seg> b=new ArrayList<>();
        for(int i=0;i<m;i++)b.add(new seg(sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble()));
        List<seg> oa=outer(a);
        int ans=Integer.MAX_VALUE;
        for(seg sa:a)if(dist(sa.x1,sa.y1,sa.x2,sa.y2)>=eps){
            double anga=Math.atan2(sa.y2-sa.y1,sa.x2-sa.x1);
            for(seg sb:b)if(dist(sb.x1,sb.y1,sb.x2,sb.y2)>=eps){
                for(int d=0;d<2;d++){
                    double bx1=d==0?sb.x1:sb.x2,by1=d==0?sb.y1:sb.y2,bx2=d==0?sb.x2:sb.x1,by2=d==0?sb.y2:sb.y1;
                    double th=anga-Math.atan2(by2-by1,bx2-bx1),cs=Math.cos(th),sn=Math.sin(th);
                    double rx=bx1*cs-by1*sn,ry=bx1*sn+by1*cs;
                    double[][] anc={{sa.x1,sa.y1},{sa.x2-(bx2*cs-by2*sn-rx),sa.y2-(bx2*sn+by2*cs-ry)}};
                    for(double[] p:anc){
                        double dx=p[0]-rx,dy=p[1]-ry;
                        List<seg> tb=new ArrayList<>();
                        for(seg s:b)tb.add(new seg(s.x1*cs-s.y1*sn+dx,s.x1*sn+s.y1*cs+dy,s.x2*cs-s.y2*sn+dx,s.x2*sn+s.y2*cs+dy));
                        List<seg> ob=outer(tb);
                        if(valid(tb,a,oa,ob))ans=Math.min(ans,cuts(ob,a,oa));
                    }
                }
            }
        }
        System.out.print(ans==Integer.MAX_VALUE?-1:ans);
        sc.close();
    }
}