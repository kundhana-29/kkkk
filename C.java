import java.util.*;
class C{
    static class node implements Comparable<node>{
        String w;
        int sc;
        node(String w,int sc){
            this.w=w;
            this.sc=sc;
        }
        public int compareTo(node o){
            if(this.sc!=o.sc){
                return o.sc-this.sc;
            }
            return this.w.compareTo(o.w);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()){
            sc.close();
            return;
        }
        int n=sc.nextInt();
        int p=sc.nextInt();
        int t=sc.nextInt();
        int q=sc.nextInt();
        int k=sc.nextInt();
        int b=sc.nextInt();
        String[] words=new String[n];
        int[] freq=new int[n];
        for(int i=0;i<n;i++){
            words[i]=sc.next();
            freq[i]=sc.nextInt();
        }
        Map<String,Integer> mp=new HashMap<>();
        for(int i=0;i<p;i++){
            String c1=sc.next();
            String c2=sc.next();
            int wt=sc.nextInt();
            String key=c1+c2;
            mp.put(key,mp.getOrDefault(key,0)+wt);
        }
        for(int i=0;i<t;i++){
            String c1=sc.next();
            String c2=sc.next();
            String c3=sc.next();
            int wt=sc.nextInt();
            String key=c1+c2+c3;
            mp.put(key,mp.getOrDefault(key,0)+wt);
        }
        int[] base=new int[n];
        for(int i=0;i<n;i++){
            int tr=0;
            String w=words[i];
            int len=w.length();
            for(int j=0;j+1<len;j++){
                String sub=w.substring(j,j+2);
                tr+=mp.getOrDefault(sub,0);
            }
            for(int j=0;j+2<len;j++){
                String sub=w.substring(j,j+3);
                tr+=mp.getOrDefault(sub,0);
            }
            base[i]=freq[i]+tr;
        }
        int[] sel=new int[n];
        StringBuilder out=new StringBuilder();
        for(int i=0;i<q;i++){
            String cmd=sc.next();
            String arg=sc.next();
            if(cmd.equals("SELECT")){
                for(int j=0;j<n;j++){
                    if(words[j].equals(arg)){
                        sel[j]++;
                        break;
                    }
                }
            }else if(cmd.equals("TYPE")){
                List<node> lst=new ArrayList<>();
                for(int j=0;j<n;j++){
                    if(words[j].startsWith(arg)){
                        int tot=base[j]+sel[j]*b;
                        lst.add(new node(words[j],tot));
                    }
                }
                int cnt=lst.size();
                out.append(cnt).append("\n");
                if(cnt>0){
                    Collections.sort(lst);
                    int lim=Math.min(k,cnt);
                    for(int j=0;j<lim;j++){
                        out.append(lst.get(j).w).append(" ").append(lst.get(j).sc).append("\n");
                    }
                }
            }
        }
        System.out.print(out.toString());
        sc.close();
    }
}