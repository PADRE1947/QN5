public class GatewayConfig {

    private static GatewayConfig instance;

    private final String smsGatewayUrl;
    private final String emailGatewayUrl;

    // private constructor prevents external instantiation
    private GatewayConfig() {
        this.smsGatewayUrl = "https://sms.pesalink.co.ug/api";
        this.emailGatewayUrl = "https://mail.pesalink.co.ug/api";
    }

    public static GatewayConfig getInstance() {
        if (instance == null) {
            instance = new GatewayConfig(); // lazy instantiation -- created on first use
        }
        return instance;
    }

    public String getSmsGatewayUrl() {
        return smsGatewayUrl;
    }

    public String getEmailGatewayUrl() {
        return emailGatewayUrl;
    }
}
