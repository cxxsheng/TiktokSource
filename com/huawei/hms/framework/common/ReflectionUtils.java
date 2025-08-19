package com.huawei.hms.framework.common;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
public class ReflectionUtils {
    public static Class<?> getClass(String str) {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        if (str == null) {
            return null;
        }
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        } catch (ClassNotFoundException unused) {
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        }
    }

    public static boolean checkCompatible(String str) {
        try {
            tryLoadClass(str);
            return true;
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("ClassNotFoundException");
            Logger.w("ReflectionUtils", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static void tryLoadClass(String str) throws ClassNotFoundException {
        ClassLoader classLoader = ReflectionUtils.class.getClassLoader();
        if (classLoader != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str);
            return;
        }
        throw new ClassNotFoundException("not found classloader");
    }

    public static Field getField(Object obj, String str) throws NoSuchFieldException {
        if (obj != null && !TextUtils.isEmpty(str)) {
            try {
                final Field declaredField = obj.getClass().getDeclaredField(str);
                AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.ReflectionUtils.2
                    @Override // java.security.PrivilegedAction
                    public Object run() throws SecurityException {
                        declaredField.setAccessible(true);
                        return null;
                    }
                });
                return declaredField;
            } catch (IllegalArgumentException e) {
                Logger.e("ReflectionUtils", "Exception in getField :: IllegalArgumentException:", e);
            } catch (NoSuchFieldException e2) {
                Logger.e("ReflectionUtils", "Exception in getField :: NoSuchFieldException:", e2);
                return null;
            } catch (SecurityException e3) {
                Logger.e("ReflectionUtils", "not security int method getField,SecurityException:", e3);
                return null;
            }
        }
        return null;
    }

    public static Object getFieldObj(Object obj, String str) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Object obj2 = null;
        if (obj != null && !TextUtils.isEmpty(str)) {
            try {
                final Field declaredField = obj.getClass().getDeclaredField(str);
                AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.ReflectionUtils.1
                    @Override // java.security.PrivilegedAction
                    public Object run() throws SecurityException {
                        declaredField.setAccessible(true);
                        return null;
                    }
                });
                obj2 = declaredField.get(obj);
                return obj2;
            } catch (IllegalAccessException e) {
                Logger.e("ReflectionUtils", "Exception in getFieldObj :: IllegalAccessException:", e);
            } catch (IllegalArgumentException e2) {
                Logger.e("ReflectionUtils", "Exception in getFieldObj :: IllegalArgumentException:", e2);
                return obj2;
            } catch (NoSuchFieldException e3) {
                Logger.e("ReflectionUtils", "Exception in getFieldObj :: NoSuchFieldException:", e3);
                return obj2;
            } catch (SecurityException e4) {
                Logger.e("ReflectionUtils", "not security int method getFieldObj,SecurityException:", e4);
                return obj2;
            }
        }
        return obj2;
    }

    public static Object getStaticFieldObj(String str, String str2) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Object obj = null;
        if (str == null) {
            return null;
        }
        Class<?> cls = getClass(str);
        if (cls != null && !TextUtils.isEmpty(str2)) {
            try {
                final Field declaredField = cls.getDeclaredField(str2);
                AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.ReflectionUtils.3
                    @Override // java.security.PrivilegedAction
                    public Object run() throws SecurityException {
                        declaredField.setAccessible(true);
                        return null;
                    }
                });
                obj = declaredField.get(cls);
                return obj;
            } catch (IllegalAccessException e) {
                Logger.e("ReflectionUtils", "Exception in getFieldObj :: IllegalAccessException:", e);
            } catch (IllegalArgumentException e2) {
                Logger.e("ReflectionUtils", "Exception in getFieldObj :: IllegalArgumentException:", e2);
                return obj;
            } catch (NoSuchFieldException e3) {
                Logger.e("ReflectionUtils", "Exception in getFieldObj :: NoSuchFieldException:", e3);
                return obj;
            } catch (SecurityException e4) {
                Logger.e("ReflectionUtils", "not security int method getStaticFieldObj,SecurityException:", e4);
                return obj;
            }
        }
        return obj;
    }

    public static Object invoke(Object obj, Method method, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
        } catch (RuntimeException e) {
            Logger.e("ReflectionUtils", "RuntimeException in invoke:", e);
            return null;
        } catch (Exception e2) {
            Logger.e("ReflectionUtils", "Exception in invoke:", e2);
            return null;
        }
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null && str != null) {
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException e) {
                Logger.e("ReflectionUtils", "NoSuchMethodException:", e);
                return null;
            } catch (SecurityException e2) {
                Logger.e("ReflectionUtils", "SecurityException:", e2);
                return null;
            }
        }
        Logger.w("ReflectionUtils", "targetClass is  null pr name is null:");
        return null;
    }

    public static Object invokeStaticMethod(String str, String str2, Object... objArr) {
        Class[] clsArr;
        if (str == null) {
            return null;
        }
        if (objArr != null) {
            int length = objArr.length;
            clsArr = new Class[length];
            for (int i = 0; i < length; i++) {
                setClassType(clsArr, objArr[i], i);
            }
        } else {
            clsArr = null;
        }
        Method method = getMethod(getClass(str), str2, clsArr);
        if (method == null) {
            return null;
        }
        return invoke(null, method, objArr);
    }

    public static boolean checkCompatible(String str, String str2, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        try {
            if (str != null && str2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredMethod(str2, clsArr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has method : ");
                sb.append(str2);
                Logger.v("ReflectionUtils", StringBuilderCache.release(sb));
                return true;
            }
            Logger.w("ReflectionUtils", "targetClass is  null or name is null:");
            return false;
        } catch (RuntimeException unused) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" RuntimeException");
            Logger.w("ReflectionUtils", StringBuilderCache.release(sb2));
            return false;
        } catch (Exception unused2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append(" NoSuchMethodException");
            Logger.w("ReflectionUtils", StringBuilderCache.release(sb3));
            return false;
        }
    }

    public static void setClassType(Class<?>[] clsArr, Object obj, int i) {
        if (obj instanceof Integer) {
            clsArr[i] = Integer.TYPE;
            return;
        }
        if (obj instanceof Long) {
            clsArr[i] = Long.TYPE;
            return;
        }
        if (obj instanceof Double) {
            clsArr[i] = Double.TYPE;
            return;
        }
        if (obj instanceof Float) {
            clsArr[i] = Float.TYPE;
            return;
        }
        if (obj instanceof Boolean) {
            clsArr[i] = Boolean.TYPE;
            return;
        }
        if (obj instanceof Character) {
            clsArr[i] = Character.TYPE;
            return;
        }
        if (obj instanceof Byte) {
            clsArr[i] = Byte.TYPE;
            return;
        }
        if (obj instanceof Void) {
            clsArr[i] = Void.TYPE;
        } else if (obj instanceof Short) {
            clsArr[i] = Short.TYPE;
        } else {
            clsArr[i] = obj.getClass();
        }
    }

    public static Object invokeStaticMethod(String str, String str2, Class<?>[] clsArr, Object... objArr) {
        Method method = getMethod(getClass(str), str2, clsArr);
        if (method == null) {
            return null;
        }
        return invoke(null, method, objArr);
    }
}
