package com.ss.android.ugc.nimbleworker.helper;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes21.dex */
public class ReflectHelper {
    public static volatile Method accessibleSet;
    public static volatile Method classGetDeclaredField;
    public static volatile Method classGetDeclaredMethod;
    public static volatile Method fieldGet;

    public static Method accessibleSet() throws NoSuchMethodException, SecurityException {
        Method method = accessibleSet;
        if (method == null) {
            Method declaredMethod = AccessibleObject.class.getDeclaredMethod("setAccessible", Boolean.TYPE);
            accessibleSet = declaredMethod;
            return declaredMethod;
        }
        return method;
    }

    public static Method classGetDeclaredField() throws NoSuchMethodException, SecurityException {
        Method method = classGetDeclaredField;
        if (method == null) {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            classGetDeclaredField = declaredMethod;
            return declaredMethod;
        }
        return method;
    }

    public static Method classGetDeclaredMethod() throws NoSuchMethodException, SecurityException {
        Method method = classGetDeclaredMethod;
        if (method == null) {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            classGetDeclaredMethod = declaredMethod;
            return declaredMethod;
        }
        return method;
    }

    public static Method fieldGet() throws NoSuchMethodException, SecurityException {
        Method method = fieldGet;
        if (method == null) {
            Method declaredMethod = Field.class.getDeclaredMethod(FetchV3Method.METHOD_GET, Object.class);
            fieldGet = declaredMethod;
            return declaredMethod;
        }
        return method;
    }

    public static Method method(Class<?> cls, String str) {
        return method(cls, str, null);
    }

    public static Field field(Class<?> cls, String str) {
        return (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(classGetDeclaredField(), cls, new Object[]{str});
    }

    public static Object getInstanceField(Class<?> cls, String str, Object obj) {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static Method method(Class<?> cls, String str, Class<?>[] clsArr) {
        return (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(classGetDeclaredMethod(), cls, new Object[]{str, clsArr});
    }

    public static Object methodInvoke(Class<?> cls, String str, Object obj, Object... objArr) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method(cls, str), obj, objArr);
    }
}
