package Code;

public class product_code {
    
    int TransactionID;
    int CustomerID;
    int ProductID;
    String ProductName;
    double Quantity;
    double PriceperUnit;
    String Date;
    double TotalPrice;
    String Region;

    public product_code(int TransactionID, int CustomerID, int ProductID, String ProductName, double Quantity, double PriceperUnit, String Date, double TotalPrice, String Region) {
        this.TransactionID = TransactionID;
        this.CustomerID = CustomerID;
        this.ProductID = ProductID;
        this.ProductName = ProductName;
        this.Quantity = Quantity;
        this.PriceperUnit = PriceperUnit;
        this.Date = Date;
        this.TotalPrice = TotalPrice;
        this.Region = Region;
    }

    public int getTransactionID() {
        return TransactionID;
    }

    public void setTransactionID(int TransactionID) {
        this.TransactionID = TransactionID;
    }

    public int getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(int CustomerID) {
        this.CustomerID = CustomerID;
    }

    public int getProductID() {
        return ProductID;
    }

    public void setProductID(int ProductID) {
        this.ProductID = ProductID;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    public double getQuantity() {
        return Quantity;
    }

    public void setQuantity(double Quantity) {
        this.Quantity = Quantity;
    }

    public double getPriceperUnit() {
        return PriceperUnit;
    }

    public void setPriceperUnit(double PriceperUnit) {
        this.PriceperUnit = PriceperUnit;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public double getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(double TotalPrice) {
        this.TotalPrice = TotalPrice;
    }

    public String getRegion() {
        return Region;
    }

    public void setRegion(String Region) {
        this.Region = Region;
    }

    
}
