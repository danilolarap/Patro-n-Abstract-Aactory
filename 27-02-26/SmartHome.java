// SmartHome.java

// ===== ABSTRACT PRODUCTS =====
interface LightSystem {
    void turnOn();
}

interface ClimateControl {
    void setTemperature(int temperature);
}

interface SecuritySystem {
    void activate();
}

// ===== ABSTRACT FACTORY =====
interface SmartHomeFactory {
    LightSystem createLightSystem();
    ClimateControl createClimateControl();
    SecuritySystem createSecuritySystem();
}

// ===== CLIENT =====
class SmartHomeApplication {

    private final LightSystem light;
    private final ClimateControl climate;
    private final SecuritySystem security;

    public SmartHomeApplication(SmartHomeFactory factory) {
        this.light = factory.createLightSystem();
        this.climate = factory.createClimateControl();
        this.security = factory.createSecuritySystem();
    }

    public void startSystem() {
        light.turnOn();
        climate.setTemperature(22);
        security.activate();
    }
}

// ===== MAIN + CONCRETE FACTORIES =====
public class SmartHome {

    // ===== BASIC FACTORY =====
    static class BasicFactory implements SmartHomeFactory {

        public LightSystem createLightSystem() {
            return () -> System.out.println("Basic Light: Simple lighting activated.");
        }

        public ClimateControl createClimateControl() {
            return temp -> System.out.println("Basic Climate: Temperature set to " + temp + "°C.");
        }

        public SecuritySystem createSecuritySystem() {
            return () -> System.out.println("Basic Security: Alarm activated.");
        }
    }

    // ===== PREMIUM FACTORY =====
    static class PremiumFactory implements SmartHomeFactory {

        public LightSystem createLightSystem() {
            return () -> System.out.println("Premium Light: Dimmable smart lighting activated.");
        }

        public ClimateControl createClimateControl() {
            return temp -> System.out.println("Premium Climate: Optimized temperature set to " + temp + "°C.");
        }

        public SecuritySystem createSecuritySystem() {
            return () -> System.out.println("Premium Security: Motion sensors activated.");
        }
    }

    // ===== LUXURY FACTORY =====
    static class LuxuryFactory implements SmartHomeFactory {

        public LightSystem createLightSystem() {
            return () -> System.out.println("Luxury Light: AI adaptive lighting activated.");
        }

        public ClimateControl createClimateControl() {
            return temp -> System.out.println("Luxury Climate: AI climate set to " + temp + "°C.");
        }

        public SecuritySystem createSecuritySystem() {
            return () -> System.out.println("Luxury Security: Facial recognition activated.");
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        System.out.println("=== BASIC SMART HOME ===");
        SmartHomeApplication basic = new SmartHomeApplication(new BasicFactory());
        basic.startSystem();

        System.out.println("\n=== PREMIUM SMART HOME ===");
        SmartHomeApplication premium = new SmartHomeApplication(new PremiumFactory());
        premium.startSystem();

        System.out.println("\n=== LUXURY SMART HOME ===");
        SmartHomeApplication luxury = new SmartHomeApplication(new LuxuryFactory());
        luxury.startSystem();
    }
}