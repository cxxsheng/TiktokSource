package com.bytedance.common.jato.util;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class DoubleReflector {
    public static Method mForNameMethod;
    public static Method mGetDeclaredConstructorMethod;
    public static Method mGetDeclaredFieldMethod;
    public static Method mGetDeclaredMethod;

    static {
        try {
            mGetDeclaredFieldMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            mGetDeclaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            mGetDeclaredConstructorMethod = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            mForNameMethod = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.uti.DoubleReflector", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Class<?> getClass(String str) {
        Method method;
        Class<?> cls;
        if (Build.VERSION.SDK_INT < 29 || (method = mForNameMethod) == null || (cls = (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str})) == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        }
        return cls;
    }

    public static Constructor getConstructor(Class<?> cls, Class<?>... clsArr) {
        Method method;
        Constructor constructor;
        if (Build.VERSION.SDK_INT < 29 || (method = mGetDeclaredConstructorMethod) == null || (constructor = (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{clsArr})) == null) {
            return cls.getDeclaredConstructor(clsArr);
        }
        return constructor;
    }

    public static Field getField(Class<?> cls, String str) {
        Method method;
        Field field;
        if (Build.VERSION.SDK_INT < 29 || (method = mGetDeclaredFieldMethod) == null || (field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str})) == null) {
            return cls.getDeclaredField(str);
        }
        return field;
    }

    public static Object readField(Object obj, String str) {
        try {
            Field field = getField(obj.getClass(), str);
            field.setAccessible(true);
            return field.get(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.uti.DoubleReflector", "readField", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) {
        Method method;
        Method method2;
        if (Build.VERSION.SDK_INT < 29 || (method = mGetDeclaredMethod) == null || (method2 = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str, clsArr})) == null) {
            return cls.getDeclaredMethod(str, clsArr);
        }
        return method2;
    }
}
