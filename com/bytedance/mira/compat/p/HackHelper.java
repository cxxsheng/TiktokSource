package com.bytedance.mira.compat.p;

import X.C02TK;
import X.C02TL;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class HackHelper {
    public static Map<String, Field> sFieldCache = new HashMap();
    public static Map<String, Method> sMethodCache = new HashMap();
    public static Map<String, Constructor> sConstructorCache = new HashMap();
    public static Map<String, Class> sClassCache = new HashMap();

    static {
        try {
            C02TL.LJ(HackHelperImpl.class, "classLoader", null);
            MiraLogger.LJ("mira/init", "HackHelper HackHelperImpl use BootClassLoader");
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "HackHelperinit failed", e);
        }
    }

    public static Class<?> getClass(String str) {
        Class<?> cls;
        C02TK.LIZ(str, "The class name can not be null !!!");
        synchronized (sClassCache) {
            cls = sClassCache.get(str);
        }
        if (cls != null) {
            return cls;
        }
        try {
            Class<?> cls2 = HackHelperImpl.getClass(str);
            if (cls2 != null) {
                synchronized (sClassCache) {
                    sClassCache.put(str, cls2);
                }
                return cls2;
            }
            return cls2;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HackHelper");
            sb.append(String.format("getClass %s failed !!!", str));
            MiraLogger.LJFF("mira", StringBuilderCache.release(sb), th);
            return null;
        }
    }

    public static String getFieldKey(Class<?> cls, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append("#");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static Constructor getConstructor(Class<?> cls, Class<?>... clsArr) throws SecurityException {
        Constructor constructor;
        C02TK.LIZ(cls, "The class must not be null !!!");
        String methodKey = getMethodKey(cls, "clinit", clsArr);
        synchronized (sConstructorCache) {
            constructor = sConstructorCache.get(methodKey);
        }
        if (constructor != null) {
            if (!constructor.isAccessible()) {
                constructor.setAccessible(true);
            }
            return constructor;
        }
        try {
            Constructor constructor2 = HackHelperImpl.getConstructor(cls, clsArr);
            if (constructor2 != null) {
                synchronized (sConstructorCache) {
                    sConstructorCache.put(methodKey, constructor2);
                }
                return constructor2;
            }
            return constructor2;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HackHelper");
            sb.append(String.format("getConstructor %s failed !!!", cls.getName()));
            MiraLogger.LJFF("mira", StringBuilderCache.release(sb), th);
            return null;
        }
    }

    public static Field getField(Class<?> cls, String str) throws SecurityException {
        Field field;
        C02TK.LIZ(cls, "The class must not be null !!!");
        if (!TextUtils.isEmpty(str)) {
            String fieldKey = getFieldKey(cls, str);
            synchronized (sFieldCache) {
                field = sFieldCache.get(fieldKey);
            }
            if (field != null) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return field;
            }
            try {
                Field field2 = HackHelperImpl.getField(cls, str);
                if (field2 != null) {
                    synchronized (sFieldCache) {
                        sFieldCache.put(fieldKey, field2);
                    }
                    return field2;
                }
                return field2;
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HackHelper");
                sb.append(String.format("getField %s#%s failed !!!", cls.getName(), str));
                MiraLogger.LJFF("mira", StringBuilderCache.release(sb), th);
                return null;
            }
        }
        throw new IllegalArgumentException("The field name must not be blank !!!");
    }

    public static String getMethodKey(Class<?> cls, String str, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getName());
        sb.append("#");
        sb.append(str);
        if (clsArr != null && clsArr.length > 0) {
            for (Class<?> cls2 : clsArr) {
                sb.append(cls2.getName());
                sb.append("#");
            }
        } else {
            sb.append(Void.class.getName());
        }
        return sb.toString();
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) throws SecurityException {
        Method method;
        C02TK.LIZ(cls, "The class must not be null !!!");
        if (!TextUtils.isEmpty(str)) {
            String methodKey = getMethodKey(cls, str, clsArr);
            synchronized (sMethodCache) {
                method = sMethodCache.get(methodKey);
            }
            if (method != null) {
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                return method;
            }
            try {
                Method method2 = HackHelperImpl.getMethod(cls, str, clsArr);
                if (method2 != null) {
                    synchronized (sMethodCache) {
                        sMethodCache.put(methodKey, method2);
                    }
                    return method2;
                }
                return method2;
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HackHelper");
                sb.append(String.format("getMethod %s#%s failed !!!", cls.getName(), str));
                MiraLogger.LJFF("mira", StringBuilderCache.release(sb), th);
                return null;
            }
        }
        throw new IllegalArgumentException("The method name must not be blank !!!");
    }
}
