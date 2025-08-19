package com.relax.embedding;

import X.C02PO;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ReflectionRegistry {
    public static Map<String, Map<C02PO, Method>> registry = new HashMap();
    public static final Object lock = new Object();

    public static boolean hasHostFunction(String str) {
        synchronized (lock) {
            if (registry.get(str) == null) {
                return false;
            }
            return true;
        }
    }

    public static Object invokeMethod(String str, String str2, Object... objArr) {
        Method method;
        try {
            synchronized (lock) {
                Map<C02PO, Method> map = registry.get(str);
                if (map != null) {
                    method = map.get(new C02PO(str2));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Class not registered: ");
                    sb.append(str);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
            if (method != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, objArr);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Method not registered: ");
            sb2.append(str2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        } catch (IllegalAccessException | InvocationTargetException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void registerMethod(String str, String str2, String str3, Class<?>... clsArr) {
        Map<C02PO, Method> map;
        try {
            synchronized (lock) {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2).getDeclaredMethod(str3, clsArr);
                declaredMethod.setAccessible(true);
                if (registry.containsKey(str)) {
                    map = registry.get(str);
                } else {
                    map = new HashMap<>();
                    registry.put(str, map);
                }
                map.put(new C02PO(str3), declaredMethod);
            }
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
