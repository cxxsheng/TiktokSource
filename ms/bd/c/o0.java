package ms.bd.c;

import android.content.Context;
import android.location.LocationManager;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;

/* loaded from: classes3.dex */
public final class o0 {
    public static p0 a(Context context, String str) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Class<?>[] interfaces;
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f9b15c", new byte[]{123, 52, 18, 68, 30, 125, 106, 22}));
            if (locationManager == null) {
                return p0.a(-10);
            }
            Field[] declaredFields = locationManager.getClass().getDeclaredFields();
            if (declaredFields == null) {
                return p0.a(-20);
            }
            for (Field field : declaredFields) {
                field.setAccessible(true);
                try {
                    Object obj = field.get(locationManager);
                    if (obj != null && !(obj instanceof String) && (interfaces = obj.getClass().getInterfaces()) != null && interfaces.length != 0 && str.equals(interfaces[0].getName())) {
                        return new p0(field.getName(), obj.getClass().getName(), obj instanceof Proxy ? 1 : 0);
                    }
                } catch (IllegalAccessException unused) {
                    return p0.a(-21);
                }
            }
            return p0.a(-22);
        } catch (Throwable unused2) {
            return p0.a(-11);
        }
    }

    public static p0 b(Context context, String str) {
        try {
            return a(context, str);
        } catch (Throwable th) {
            return p0.a(th);
        }
    }
}
