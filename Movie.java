public class Movie extends Product{
    private String director;

    public Movie() {
    }

    public Movie(String name, double price, String director) {
        super(name, price);
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public double getDiscount() {
        double price = getPrice();
        if(price < 50)
            return price;
        if(price < 100)
            return price * 0.95;
        else
            return price * 0.80;
    }

    @Override
    public String toString() {
        return "Movie: " +
                "\nName: " + getName() +
                "\nPrice: " + getPrice() +
                "\nDirector: " + getDirector();
    }
}
