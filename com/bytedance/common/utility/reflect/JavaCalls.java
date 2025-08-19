package com.bytedance.common.utility.reflect;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class JavaCalls {
    public static final Map<Class<?>, Class<?>> PRIMITIVE_MAP;

    static {
        HashMap map = new HashMap();
        PRIMITIVE_MAP = map;
        Class cls = Boolean.TYPE;
        map.put(Boolean.class, cls);
        map.put(Byte.class, Byte.TYPE);
        map.put(Character.class, Character.TYPE);
        map.put(Short.class, Short.TYPE);
        Class cls2 = Integer.TYPE;
        map.put(Integer.class, cls2);
        Class cls3 = Float.TYPE;
        map.put(Float.class, cls3);
        Class cls4 = Long.TYPE;
        map.put(Long.class, cls4);
        map.put(Double.class, Double.TYPE);
        map.put(cls, cls);
        Class cls5 = Byte.TYPE;
        map.put(cls5, cls5);
        Class cls6 = Character.TYPE;
        map.put(cls6, cls6);
        Class cls7 = Short.TYPE;
        map.put(cls7, cls7);
        map.put(cls2, cls2);
        map.put(cls3, cls3);
        map.put(cls4, cls4);
        Class cls8 = Double.TYPE;
        map.put(cls8, cls8);
    }

    public static <T> T newEmptyInstance(Class<?> cls) {
        try {
            return (T) newEmptyInstanceOrThrow(cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "neempins1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Class<?>[] getParameterTypes(Object... objArr) {
        Class<?> cls;
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                if (obj instanceof JavaParam) {
                    clsArr[i] = ((JavaParam) obj).clazz;
                } else {
                    cls = obj.getClass();
                }
            } else {
                cls = null;
            }
            clsArr[i] = cls;
        }
        return clsArr;
    }

    public static Object[] getParameters(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            Object[] objArr2 = new Object[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                if (obj != null && (obj instanceof JavaParam)) {
                    objArr2[i] = ((JavaParam) obj).obj;
                } else {
                    objArr2[i] = obj;
                }
            }
            return objArr2;
        }
        return null;
    }

    public static <T> T newEmptyInstanceOrThrow(Class<?> cls) throws SecurityException {
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors != null && declaredConstructors.length != 0) {
            Constructor<?> constructor = declaredConstructors[0];
            constructor.setAccessible(true);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes != null && parameterTypes.length != 0) {
                Object[] objArr = new Object[parameterTypes.length];
                for (int i = 0; i < parameterTypes.length; i++) {
                    objArr[i] = getDefaultValue(parameterTypes[i]);
                }
                return (T) constructor.newInstance(objArr);
            }
            return (T) constructor.newInstance(new Object[0]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't get even one available constructor for ");
        sb.append(cls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static Object getDefaultValue(Class<?> cls) {
        if (!Integer.TYPE.equals(cls) && !Integer.class.equals(cls) && !Byte.TYPE.equals(cls) && !Byte.class.equals(cls) && !Short.TYPE.equals(cls) && !Short.class.equals(cls) && !Long.TYPE.equals(cls) && !Long.class.equals(cls) && !Double.TYPE.equals(cls) && !Double.class.equals(cls) && !Float.TYPE.equals(cls) && !Float.class.equals(cls)) {
            if (!Boolean.TYPE.equals(cls) && !Boolean.class.equals(cls)) {
                if (!Character.TYPE.equals(cls) && !Character.class.equals(cls)) {
                    return null;
                }
                return (char) 0;
            }
            return Boolean.FALSE;
        }
        return 0;
    }

    public static class JavaParam<T> {
        public final Class<? extends T> clazz;
        public final T obj;

        public JavaParam(Class<? extends T> cls, T t2) {
            this.clazz = cls;
            this.obj = t2;
        }
    }

    public static Object newInstanceOrThrow(String str, Object... objArr) {
        return newInstanceOrThrow((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), getParameters(objArr));
    }

    public static <T> T getField(Object obj, String str) {
        try {
            return (T) getFieldOrThrow(obj, str);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "gfie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.ref24.jav1", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static <T> T newInstance(Class<?> cls, Object... objArr) {
        try {
            return (T) newInstanceOrThrow(cls, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "neins1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <T> T newInstanceOrThrow(Class<?> cls, Object... objArr) {
        return (T) cls.getConstructor(getParameterTypes(objArr)).newInstance(getParameters(objArr));
    }

    public static <T> T getFieldOrThrow(Object obj, String str) throws NoSuchFieldException, SecurityException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "gfieorthr2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return (T) declaredField.get(obj);
    }

    public static Object newInstance(String str, Object... objArr) {
        try {
            return newInstanceOrThrow(str, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "neins1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean compareClassLists(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            if (clsArr2 == null || clsArr2.length == 0) {
                return true;
            }
            return false;
        }
        if (clsArr2 == null) {
            if (clsArr.length == 0) {
                return true;
            }
            return false;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (!clsArr[i].isAssignableFrom(clsArr2[i])) {
                Map<Class<?>, Class<?>> map = PRIMITIVE_MAP;
                if (!map.containsKey(clsArr[i]) || !map.get(clsArr[i]).equals(map.get(clsArr2[i]))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static <T> T callMethod(Object obj, String str, Object... objArr) {
        try {
            return (T) callMethodOrThrow(obj, str, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "calmet", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <T> T callMethodOrThrow(Object obj, String str, Object... objArr) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getDeclaredMethod(obj.getClass(), str, getParameterTypes(objArr)), obj, getParameters(objArr));
    }

    public static <T> T callStaticMethod(String str, String str2, Object... objArr) {
        try {
            return (T) callStaticMethodOrThrow((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "calsta3met", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <T> T callStaticMethodOrThrow(Class<?> cls, String str, Object... objArr) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getDeclaredMethod(cls, str, getParameterTypes(objArr)), null, getParameters(objArr));
    }

    public static void setField(Object obj, String str, Object obj2) throws SecurityException, IllegalArgumentException {
        try {
            setFieldOrThrow(obj, str, obj2);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "sefie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.ref24.jav1", "sefie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static <T> T callStaticMethodOrThrow(String str, String str2, Object... objArr) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getDeclaredMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2, getParameterTypes(objArr)), null, getParameters(objArr));
    }

    public static Method findMethodByName(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str != null) {
            for (Method method : methodArr) {
                if (method.getName().equals(str) && compareClassLists(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        }
        throw new NullPointerException("Method name must not be null.");
    }

    public static Method getDeclaredMethod(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method methodFindMethodByName = findMethodByName(cls.getDeclaredMethods(), str, clsArr);
        if (methodFindMethodByName == null) {
            if (cls.getSuperclass() != null) {
                return getDeclaredMethod(cls.getSuperclass(), str, clsArr);
            }
            throw new NoSuchMethodException();
        }
        methodFindMethodByName.setAccessible(true);
        return methodFindMethodByName;
    }

    public static void setFieldOrThrow(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        do {
            try {
                declaredField = superclass.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.jav1", "sefieorthr2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new NoSuchFieldException();
                }
            }
        } while (declaredField == null);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }
}
