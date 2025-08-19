package com.bytedance.pangle.b.a;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class a {
    public static Map<String, Field> a = new HashMap();
    public static Map<String, Method> b = new HashMap();
    public static Map<String, Constructor> c = new HashMap();
    public static Map<String, Class> d = new HashMap();

    static {
        try {
            FieldUtils.writeField(b.class, "classLoader", (Object) null);
            ZeusLogger.w("Zeus/init_pangle", "HackHelper HackHelperImpl use BootClassLoader");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.b.a.a", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/init_pangle", "HackHelperinit failed", e);
        }
    }

    public static Field a(Class<?> cls, String str) throws SecurityException {
        Field field;
        new StringBuilder();
        String strC = O.C(cls.getName(), "#", str);
        synchronized (a) {
            field = a.get(strC);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        try {
            Field fieldA = b.a(cls, str);
            if (fieldA != null) {
                synchronized (a) {
                    a.put(strC, fieldA);
                }
                return fieldA;
            }
            return fieldA;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.b.a.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus_pangle", O.C("HackHelper", String.format("getField %s#%s failed !!!", cls.getName(), str)), th);
            return null;
        }
    }

    public static Constructor a(Class<?> cls, Class<?>... clsArr) throws SecurityException {
        Constructor constructor;
        String strB = b(cls, "clinit", clsArr);
        synchronized (c) {
            constructor = c.get(strB);
        }
        if (constructor != null) {
            if (!constructor.isAccessible()) {
                constructor.setAccessible(true);
            }
            return constructor;
        }
        try {
            Constructor constructorA = b.a(cls, clsArr);
            if (constructorA != null) {
                synchronized (c) {
                    c.put(strB, constructorA);
                }
                return constructorA;
            }
            return constructorA;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.b.a.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus_pangle", O.C("HackHelper", String.format("getConstructor %s failed !!!", cls.getName())), th);
            return null;
        }
    }

    public static String b(Class<?> cls, String str, Class<?>... clsArr) {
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

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) throws SecurityException {
        Method method;
        String strB = b(cls, str, clsArr);
        synchronized (b) {
            method = b.get(strB);
        }
        if (method != null) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method;
        }
        try {
            Method methodA = b.a(cls, str, clsArr);
            if (methodA != null) {
                synchronized (b) {
                    b.put(strB, methodA);
                }
                return methodA;
            }
            return methodA;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.b.a.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus_pangle", O.C("HackHelper", String.format("getMethod %s#%s failed !!!", cls.getName(), str)), th);
            return null;
        }
    }
}
