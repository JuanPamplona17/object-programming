public class Client {
    private String identificationDocument;
    private String name;
    private String email;
    private String cellPhoneNumber;
    private String address;

    public Client(String identificationDocument, String name, String email, String cellPhoneNumber, String address) {
        this.identificationDocument = identificationDocument;
        this.name = name;
        this.email = email;
        this.cellPhoneNumber = cellPhoneNumber;
        this.address = address;
    }

    public String getIdentificationDocument() {
        return identificationDocument;
    }

    public void setIdentificationDocument(String identificationDocument) {
        this.identificationDocument = identificationDocument;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }

    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
