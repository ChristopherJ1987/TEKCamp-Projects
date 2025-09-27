import java.math.BigDecimal;

public interface iProduct {
    public String getName();
    public void setName(String name);
    public BigDecimal getPrice(BigDecimal price);
    public boolean isExempt();
    public  boolean isImported();
}
