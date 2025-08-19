 class SmartHome {
    static class Appliance {
        private String brand;
        private double powerConsumption;
        
        public Appliance(String brand, double powerConsumption) {
            this.brand = brand;
            this.powerConsumption = powerConsumption;
        }
        
        public String getBrand() {
            return brand;
        }
        
        public double getPowerConsumption() {
            return powerConsumption;
        }
        
        public void setBrand(String brand) {
            this.brand = brand;
        }
        
        public void setPowerConsumption(double powerConsumption) {
            this.powerConsumption = powerConsumption;
        }
        
        public void turnOn() {
            System.out.println("Turning on " + brand + " appliance");
        }
        
        public void turnOff() {
            System.out.println("Turning off " + brand + " appliance");
        }
    }
    
    static class WashingMachine extends Appliance {
        private int drumSize;
        
        public WashingMachine(String brand, double powerConsumption, int drumSize) {
            super(brand, powerConsumption);
            this.drumSize = drumSize;
        }
        
        public int getDrumSize() {
            return drumSize;
        }
        
        public void setDrumSize(int drumSize) {
            this.drumSize = drumSize;
        }
        
        public void washClothes() {
            System.out.println("Washing clothes in a " + getBrand() + " washing machine");
        }
    }
    
    static class Refrigerator extends Appliance {
        private double temperature;
        
        public Refrigerator(String brand, double powerConsumption, double temperature) {
            super(brand, powerConsumption);
            this.temperature = temperature;
        }
        
        public double getTemperature() {
            return temperature;
        }
        
        public void setTemperature(double temperature) {
            this.temperature = temperature;
        }
        
        public void coolItems() {
            System.out.println("Cooling items in a " + getBrand() + " refrigerator at " + temperature + "°C");
        }
    }
    
    static class SmartWashingMachine extends WashingMachine {
        private boolean hasWiFi;
        
        public SmartWashingMachine(String brand, double powerConsumption, int drumSize, boolean hasWiFi) {
            super(brand, powerConsumption, drumSize);
            this.hasWiFi = hasWiFi;
        }
        
        public boolean hasWiFi() {
            return hasWiFi;
        }
        
        public void setHasWiFi(boolean hasWiFi) {
            this.hasWiFi = hasWiFi;
        }
        
        public void connectToWiFi() {
            if (hasWiFi) {
                System.out.println("Smart Washing Machine connected to WiFi");

            }
            else {
                System.out.println("This washing machine does not support WiFi");
            }
   
        

             
        
        }
    
    }
 }
