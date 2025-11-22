public class Client {
    private String name;
    private String clientId;

    public Client(String name, String clientId) {
        this.name = name;
        this.clientId = clientId;
    }

    public String getName() {
        return name;
    }

    public String getClientId() {
        return clientId;
    }

    @Override
    public String toString() {
        return "Client{" +
                "name='" + name + '\'' +
                ", clientId='" + clientId + '\'' +
                '}';
    }
}