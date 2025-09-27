import java.math.BigDecimal;

public class Product implements iProduct {

    String name;
    BigDecimal price;
    boolean exempt;
    boolean imported;

    public Product(String name, BigDecimal price, boolean exempt, boolean imported) {
        this.name = name;
        this.price = price;
        this.exempt = exempt;
        this.imported = imported;
    }


    @Override
    public String getName() {
        return null;
    }

    @Override
    public void setName(String name) {

    }

    @Override
    public BigDecimal getPrice(BigDecimal price) {
        return null;
    }

    @Override
    public boolean isExempt() {
        return false;
    }

    @Override
    public boolean isImported() {
        return false;
    }
}
