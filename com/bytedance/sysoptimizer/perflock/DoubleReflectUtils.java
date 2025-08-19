package com.bytedance.sysoptimizer.perflock;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class DoubleReflectUtils {
    public static final Map<String, Field> FIELD_CACHE = new HashMap();

    public static boolean isAndroidPHigher() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            if (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static String getKey(Class<?> cls, String str) {
        new StringBuilder();
        return O.C(cls.toString(), "#", str);
    }

    public static Field getField(Class<?> cls, String str) {
        if (isAndroidPHigher()) {
            try {
                return getFieldInner(cls, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.DoubleReflectUtils", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return getRealField(cls, str);
    }

    public static Object readField(Object obj, String str) {
        try {
            return getField(obj.getClass(), str).get(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.DoubleReflectUtils", "readField", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Constructor getConstructor(Class<?> cls, Class<?>... clsArr) {
        Method declaredMethod;
        Constructor constructor;
        if (Build.VERSION.SDK_INT < 29 || (declaredMethod = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class)) == null || (constructor = (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, cls, new Object[]{clsArr})) == null) {
            return cls.getDeclaredConstructor(clsArr);
        }
        return constructor;
    }

    public static Field getFieldInner(Class<?> cls, String str) {
        try {
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            field.setAccessible(true);
            return field;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.DoubleReflectUtils", "getFieldInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Field getRealField(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field field;
        String key = getKey(cls, str);
        Map<String, Field> map = FIELD_CACHE;
        synchronized (map) {
            field = map.get(key);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                Map<String, Field> map2 = FIELD_CACHE;
                synchronized (map2) {
                    map2.put(key, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.DoubleReflectUtils", "getRealField", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Method getMethodInner(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.perflock.DoubleReflectUtils", "getMethodInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
