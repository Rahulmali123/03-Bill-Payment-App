package in.ashokit;

import java.lang.reflect.Field;

public class FieldInjection {

    public static void main(String[] args) throws Exception {

        // Dependency
        CredicardPayment ccd = new CredicardPayment();

        // Load class dynamically
        Class<?> clz = Class.forName("in.ashokit.BillCOllector");

        // Create object
        Object obj = clz.getDeclaredConstructor().newInstance();
        BillCOllector billCollector = (BillCOllector) obj;

        // Field Injection using Reflection
        Field field = clz.getDeclaredField("iPayment"); // ✅ correct name
        field.setAccessible(true);
        field.set(billCollector, ccd);

        // Test
        billCollector.collectpay(2000);
    }
}
