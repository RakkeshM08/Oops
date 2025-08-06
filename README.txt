# Smart Home Device Management System

This Java project simulates a smart home system where rooms contain smart devices like lights and thermostats. It demonstrates the use of core Object-Oriented Programming (OOP) concepts such as abstraction, inheritance, encapsulation, and polymorphism.

## 📦 Project Structure and Class Descriptions

### 🔹 House.java
- **Extends**: None
- **Implements**: None
- **Fields:** None listed
- **Methods:** None listed

### 🔹 Light.java
- **Extends**: SmartDevice
- **Implements**: None
- **Fields:** None listed
- **Methods:**
  - `public setBrightnessLevel()`

### 🔹 Main.java
- **Extends**: None
- **Implements**: None
- **Fields:** None listed
- **Methods:** None listed

### 🔹 Room.java
- **Extends**: None
- **Implements**: None
- **Fields:** None listed
- **Methods:** None listed

### 🔹 SmartDevice.java
- **Extends**: None
- **Implements**: None
- **Fields:**
  - `private deviceName`
- **Methods:**
  - `public getDeviceName()`
  - `public setDeviceName()`

### 🔹 Thermostat.java
- **Extends**: SmartDevice
- **Implements**: None
- **Fields:** None listed
- **Methods:**
  - `public setTemperature()`

## 🧠 OOP Concepts Demonstrated
- **Abstraction**: Achieved through `SmartDevice` as a base class for all devices.
- **Inheritance**: `Light` and `Thermostat` extend `SmartDevice`.
- **Encapsulation**: Use of private fields and public getters/setters.
- **Polymorphism**: Devices are treated generically through `SmartDevice` references in `Room` or `House`.

## 📌 Sample Output (Expected)
```
Room added: Living Room
Device added: Light (Living Room)
Device added: Thermostat (Living Room)
Turning on all devices in Living Room...
Light is now ON
Thermostat is now ON
Device Status:
Light: ON, Brightness: 75%
Thermostat: ON, Temperature: 22.5°C
```

## ▶️ How to Run
1. Compile all `.java` files.
2. Run the `Main` class.
3. The console will show how devices are managed across rooms.

## 🧑‍💻 Author
- Created for demonstration on **August 5, 2025**