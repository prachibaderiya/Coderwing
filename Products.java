class Products{
     int id;
    String name;
    int quantity;
    double price;
    public Products(int id,String name,int quantity,double price){
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
    public void display(){
        System.out.println("id : " + id + "name :" + name + "quntity : " + quantity + "price :" + price );
    }
}