package com.bytedance.sysoptimizer.java;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ReflectionUtils {
    public static HashMap<String, Field> sCacheFiled = new HashMap<>();
    public static HashMap<String, Method> sCacheMethod = new HashMap<>();
    public static Method sGetDeclaredField;
    public static Method sGetDeclaredMethod;
    public static boolean sIsInit;

    public static native boolean changeTargetSuperClassToSpecificClassOnDalvik(Class<?> cls, Class<?> cls2, String str);

    public static native boolean setModifiersForDalvik(Class<?> cls, int i, int i2, int i3, String str);

    public static boolean isArt() {
        String property = System.getProperty("java.vm.version");
        if (property != null && property.startsWith("2")) {
            return true;
        }
        return false;
    }

    static {
        sGetDeclaredField = null;
        sGetDeclaredMethod = null;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            sGetDeclaredMethod = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            sGetDeclaredField = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sys2.java.ReflectionUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void removeFinal(Field field) {
        if (field == null) {
            return;
        }
        changeAccessFlagsAboveL(field, field.getModifiers() & (-17));
    }

    public static String getSuperClassNameInDescriptor(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null) {
            return "";
        }
        return O.C("L", superclass.getName().replaceAll("[.]", "/"), ";");
    }

    public static Method getClassMethod(Class cls, String str) {
        return getClassMethod(cls, str, null);
    }

    public static Object invokeStaticMethod(Class<?> cls, String str) {
        return invokeStaticMethod(cls, str, null, null);
    }

    public static void changeAccessFlagsAboveL(Field field, int i) {
        try {
            Field declaredField = Field.class.getDeclaredField("accessFlags");
            declaredField.setAccessible(true);
            declaredField.setInt(field, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "changeAccessFlagsAboveL", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void changeSuperClass(Class<?> cls, Class<?> cls2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = Class.class.getDeclaredField("superClass");
        declaredField.setAccessible(true);
        declaredField.set(cls, cls2);
    }

    public static Object getStaticFieldObject(String str, Class cls) {
        Field classField = getClassField(cls, str);
        if (classField != null) {
            try {
                return classField.get(null);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "getStaticFieldObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static Object invokeStaticMethod(String str, String str2) {
        try {
            return invokeStaticMethod((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "invokeStaticMethod", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void changeAccessFlagsBelowLForArt(Field field, int i) {
        try {
            Field declaredField = Field.class.getDeclaredField("artField");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(field);
            Field declaredField2 = obj.getClass().getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(obj, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "changeAccessFlagsBelowLForArt", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void changeAccessFlagsBelowLForDalvik(Field field, int i) {
        if (!sIsInit) {
            sIsInit = SysOptimizer.loadOptimizerLibrary(null);
        }
        if (sIsInit) {
            try {
                Field declaredField = Field.class.getDeclaredField("slot");
                declaredField.setAccessible(true);
                declaredField.getInt(field);
                Field declaredField2 = Field.class.getDeclaredField("declaringClass");
                declaredField2.setAccessible(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "changeAccessFlagsBelowLForDalvik", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void changeIfTableFrom(Object obj, Object obj2) {
        if (obj2 != null && obj != null) {
            try {
                Class<?> cls = obj2.getClass();
                Class<?> cls2 = obj.getClass();
                Field declaredField = Class.class.getDeclaredField("ifTable");
                declaredField.setAccessible(true);
                Object[] objArr = (Object[]) declaredField.get(cls);
                if (!Arrays.equals(objArr, (Object[]) declaredField.get(cls2))) {
                    declaredField.set(cls2, objArr);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "changeIfTableFrom", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static Field getClassField(Class cls, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append(".");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (sCacheFiled.containsKey(strRelease)) {
            return sCacheFiled.get(strRelease);
        }
        Field declaredField = null;
        while (cls != null && cls != Object.class) {
            try {
                Method method = sGetDeclaredField;
                if (method != null) {
                    declaredField = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str});
                } else {
                    declaredField = cls.getDeclaredField(str);
                }
                declaredField.setAccessible(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "getClassField", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (declaredField != null) {
                sCacheFiled.put(strRelease, declaredField);
                return declaredField;
            }
            cls = cls.getSuperclass();
        }
        sCacheFiled.put(strRelease, null);
        return null;
    }

    public static Object getFieldObject(String str, Object obj) {
        Field classField = getClassField(obj.getClass(), str);
        if (classField != null) {
            try {
                return classField.get(obj);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "getFieldObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static Object invokeVoidMethod(Class<?> cls, String str, Object obj) {
        return invokeMethod(cls, str, null, null, obj);
    }

    public static Object getFieldObject(Class cls, String str, Object obj) {
        Field classField = getClassField(cls, str);
        if (classField != null) {
            try {
                return classField.get(obj);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "getFieldObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static Object getFieldObject(String str, String str2, Object obj) {
        try {
            Field classField = getClassField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2);
            if (classField != null) {
                try {
                    return classField.get(obj);
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "getFieldObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.java.ReflectionUtils", "getFieldObject", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static void setFieldObject(Object obj, String str, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        Field classField = getClassField(obj.getClass(), str);
        if (classField != null) {
            try {
                classField.set(obj, obj2);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "setFieldObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Method getClassMethod(Class cls, String str, Class<?>... clsArr) {
        if (cls != null && str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls.getName());
            sb.append(".");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (sCacheMethod.containsKey(strRelease)) {
                return sCacheMethod.get(strRelease);
            }
            Method declaredMethod = null;
            while (cls != null && cls != Object.class) {
                try {
                    Method method = sGetDeclaredMethod;
                    if (method != null) {
                        declaredMethod = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str, clsArr});
                    } else {
                        declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    }
                    declaredMethod.setAccessible(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "getClassMethod", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (declaredMethod != null) {
                    sCacheMethod.put(strRelease, declaredMethod);
                    return declaredMethod;
                }
                cls = cls.getSuperclass();
            }
            sCacheMethod.put(strRelease, null);
        }
        return null;
    }

    public static void setFieldObject(Class cls, String str, Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        Field classField = getClassField(cls, str);
        if (classField != null) {
            try {
                classField.set(obj, obj2);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.java.ReflectionUtils", "setFieldObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void changeField2Target(Object obj, Field field, Object obj2, Object obj3) {
        if (field != null && obj != null && obj2 != null && obj3 != null) {
            try {
                Class<?> cls = obj3.getClass();
                Class<?> cls2 = obj2.getClass();
                if (!cls2.equals(cls)) {
                    changeSuperClass(cls, cls2);
                }
                field.set(obj, obj3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "changeField2Target", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static Object invokeStaticMethod(Class<?> cls, String str, Class<?>[] clsArr, Object[] objArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            if (clsArr == null) {
                clsArr = new Class[0];
            }
            if (objArr == null) {
                objArr = new Object[0];
            }
            try {
                Method classMethod = getClassMethod(cls, str, clsArr);
                if (classMethod == null) {
                    return null;
                }
                classMethod.setAccessible(true);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(classMethod, null, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "invokeStaticMethod", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static Object invokeMethod(Class<?> cls, String str, Class<?>[] clsArr, Object[] objArr, Object obj) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            if (clsArr == null) {
                clsArr = new Class[0];
            }
            if (objArr == null) {
                objArr = new Object[0];
            }
            try {
                Method classMethod = getClassMethod(cls, str, clsArr);
                if (classMethod == null) {
                    return null;
                }
                classMethod.setAccessible(true);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(classMethod, obj, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.java.ReflectionUtils", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
