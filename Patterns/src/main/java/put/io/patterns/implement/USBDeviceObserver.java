package put.io.patterns.implement;

public class USBDeviceObserver implements SystemStateObserver {

    private SystemState lastState = null;

    @Override
    public void update(SystemMonitor monitor) {
        SystemState state = monitor.getLastSystemState();

        if (lastState == null) {
            lastState = state;
            return;
        }

        int previous = lastState.getUsbDevices();
        int current = state.getUsbDevices();

        if (current > previous) {
            System.out.println("> USB device connected (now: " + current + ")");
        } else if (current < previous) {
            System.out.println("> USB device disconnected (now: " + current + ")");
        }

        lastState = state;
    }
}
