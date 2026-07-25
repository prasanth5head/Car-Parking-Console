# Car Parking System - Java Console Project

A multithreaded Java Console Application implementing the Producer-Consumer pattern using `synchronized`, `wait()`, and `notifyAll()`.

## 📁 Project Structure

```
car parking console/
├── src/
│   ├── ParkingSystem.java   # Contains Producer and Consumer Runnable logic
│   └── Main.java            # Main application entry point
├── run.bat                  # Windows batch script to build and execute
└── README.md                # Project documentation
```

## 🚀 How to Run

### Option 1: Using `run.bat` (Windows Command Prompt / PowerShell)

Simply double-click `run.bat` or execute in terminal:
```cmd
run.bat
```

### Option 2: Manual Compilation & Execution

1. **Compile**:
   ```bash
   javac -d bin src/*.java
   ```

2. **Run**:
   ```bash
   java -cp bin Main
   ```

## ⚙️ How It Works

- **Producer Thread**: Fills the parking lot by adding cars (`Car1` to `Car5`) at 500ms intervals. Once full (capacity 5), it notifies the consumer and waits.
- **Consumer Thread**: Empties the parking lot by removing cars one by one at 2000ms intervals. Once empty, it notifies the producer and waits.
- **Synchronization**: Thread synchronization is managed via `synchronized (queue)`, `queue.wait()`, and `queue.notifyAll()`.
