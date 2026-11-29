class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] p=new int[n];
        int[] rank=new int[n];
        for(int i=0;i<n;i++){
            p[i]=i;
        }
        boolean[] ans=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int u=requests[i][0];
            int v=requests[i][1];
            int pu=find(p,u); 
            int pv=find(p,v);
            if(pu==pv){
                ans[i]=true;
                continue;
            }
            boolean ok=true;
            for(int[] r:restrictions){
                int x=find(p,r[0]); 
                int y=find(p,r[1]);
                if((x==pu && y==pv) || (x==pv && y==pu)){
                    ok=false;
                    break;
                }
            }
            if(ok){
                unite(p,rank,u,v);
                ans[i]=true;
            } 
            else{
                ans[i]=false;
            }
        }
        return ans;
    }
    public int find(int[] p,int x){
        while(p[x]!=x){
            p[x]=p[p[x]];
            x=p[x];
        }
        return x;
    }
    public void unite(int[] p,int[] rank,int a,int b){
        a=find(p,a);b=find(p,b);
        if(a==b) return;
        if(rank[a]<rank[b]){
            int t=a;a=b;b=t;
        }
        p[b]=a;
        if(rank[a]==rank[b]){
            rank[a]++;
        }
    }
}