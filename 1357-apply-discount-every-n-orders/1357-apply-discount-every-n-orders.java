class Cashier {
    public final int n,dis;
    public final Map<Integer, Integer> map=new HashMap<>();
    public int c=0;
    public Cashier(int n, int dis, int[] products, int[] maps) {
        this.n=n;
        this.dis=dis;
        for(int i=0;i<products.length;i++){
            map.put(products[i], maps[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        long bill=0;
        for(int j=0;j<product.length;j++){
            bill+=map.get(product[j])*amount[j];
        }
        if(c%n==0){
            return bill*(100-dis)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, dis, products, maps);
 * double param_1 = obj.getBill(product,amount);
 */