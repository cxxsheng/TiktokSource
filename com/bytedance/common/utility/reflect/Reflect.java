package com.bytedance.common.utility.reflect;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class Reflect {
    public final boolean isClass;
    public final Object object;

    public static class NULL {
    }

    public <T> T get() {
        return (T) this.object;
    }

    public Reflect create() {
        return create(new Object[0]);
    }

    public int hashCode() {
        return this.object.hashCode();
    }

    public String toString() {
        return this.object.toString();
    }

    public Class<?> type() {
        if (this.isClass) {
            return (Class) this.object;
        }
        return this.object.getClass();
    }

    public Map<String, Reflect> fields() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Class<?> clsType = type();
        do {
            for (Field field : clsType.getDeclaredFields()) {
                if ((!this.isClass) ^ Modifier.isStatic(field.getModifiers())) {
                    String name = field.getName();
                    if (!linkedHashMap.containsKey(name)) {
                        linkedHashMap.put(name, field(name, new Class[0]));
                    }
                }
            }
            clsType = clsType.getSuperclass();
        } while (clsType != null);
        return linkedHashMap;
    }

    public Reflect(Object obj) {
        this.object = obj;
    }

    public static Reflect on(Object obj) {
        return new Reflect(obj);
    }

    public Reflect(Class<?> cls) {
        this.object = cls;
        this.isClass = true;
    }

    public static Reflect on(String str) {
        return on(forName(str));
    }

    public static Object unwrap(Object obj) {
        if (obj instanceof Reflect) {
            return ((Reflect) obj).get();
        }
        return obj;
    }

    public Reflect call(String str) {
        return call(str, null, new Object[0]);
    }

    public static Class<?> forName(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "fona", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public static Reflect on(Class<?> cls) {
        return new Reflect(cls);
    }

    public static Class<?>[] types(Object... objArr) {
        Class<?> cls;
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                cls = NULL.class;
            } else {
                cls = obj.getClass();
            }
            clsArr[i] = cls;
        }
        return clsArr;
    }

    public <P> P as(Class<P> cls) {
        final boolean z = this.object instanceof Map;
        return (P) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.bytedance.common.utility.reflect.Reflect.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                int length;
                String name = method.getName();
                try {
                    return Reflect.on(Reflect.this.object).call(name, Reflect.types(objArr), objArr).get();
                } catch (ReflectException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect$1", "inv1", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
                    if (z) {
                        Map map = (Map) Reflect.this.object;
                        if (objArr == null) {
                            length = 0;
                        } else {
                            length = objArr.length;
                        }
                        if (length == 0 && name.startsWith(FetchV3Method.METHOD_GET)) {
                            return map.get(Reflect.property(name.substring(3)));
                        }
                        if (length == 0 && name.startsWith("is")) {
                            return map.get(Reflect.property(name.substring(2)));
                        }
                        if (length == 1 && name.startsWith("set")) {
                            map.put(Reflect.property(name.substring(3)), objArr[0]);
                            return null;
                        }
                    }
                    throw e;
                }
            }
        });
    }

    public boolean equals(Object obj) {
        if (obj instanceof Reflect) {
            return this.object.equals(((Reflect) obj).get());
        }
        return false;
    }

    public static <T extends AccessibleObject> T accessible(T t2) throws SecurityException {
        if (t2 == null) {
            return null;
        }
        if (t2 instanceof Member) {
            Member member = (Member) t2;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t2;
            }
        }
        if (!t2.isAccessible()) {
            t2.setAccessible(true);
        }
        return t2;
    }

    public static String property(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            return str.toLowerCase(Locale.getDefault());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, 1).toLowerCase(Locale.getDefault()));
        sb.append(str.substring(1));
        return StringBuilderCache.release(sb);
    }

    public static Class<?> wrapper(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Void.TYPE == cls) {
                return Void.class;
            }
            return cls;
        }
        return cls;
    }

    public Reflect create(Object... objArr) throws SecurityException {
        Class<?>[] clsArrTypes = types(objArr);
        try {
            return on(type().getDeclaredConstructor(clsArrTypes), objArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "c", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            for (Constructor<?> constructor : type().getDeclaredConstructors()) {
                if (match(constructor.getParameterTypes(), clsArrTypes)) {
                    return on(constructor, objArr);
                }
            }
            throw new ReflectException(e);
        }
    }

    public Field exactField(String str, Class<?>... clsArr) {
        return field0(str, clsArr);
    }

    public <T> T get(String str, Class<?>... clsArr) {
        return (T) field(str, clsArr).get();
    }

    private boolean match(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != NULL.class) {
                Class<?> clsWrapper = wrapper(clsArr[i]);
                Class<?> clsWrapper2 = wrapper(clsArr2[i]);
                if (clsWrapper == null || clsWrapper2 == null || !clsWrapper.isAssignableFrom(clsWrapper2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public Reflect field(String str, Class<?>... clsArr) {
        try {
            return on(field0(str, clsArr).get(this.object));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "field", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public Reflect set(String str, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field0(str, new Class[0]).set(this.object, unwrap(obj));
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "se", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public static Reflect on(Constructor<?> constructor, Object... objArr) {
        try {
            return on(((Constructor) accessible(constructor)).newInstance(objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    private Method similarMethod(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Class<?> clsType = type();
        for (Method method : clsType.getMethods()) {
            if (isSimilarSignature(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : clsType.getDeclaredMethods()) {
                if (isSimilarSignature(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsType = clsType.getSuperclass();
        } while (clsType != null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No similar method ");
        sb.append(str);
        sb.append(" with params ");
        sb.append(Arrays.toString(clsArr));
        sb.append(" could be found on type ");
        sb.append(type());
        sb.append(".");
        throw new NoSuchMethodException(StringBuilderCache.release(sb));
    }

    private Field field0(String str, Class<?>... clsArr) {
        Class<?> clsType = type();
        if (clsArr != null && clsArr.length > 0) {
            do {
                try {
                    for (Field field : clsType.getDeclaredFields()) {
                        Class<?> type = field.getType();
                        if (type != null && type.getName().equals(clsArr[0].getName()) && field.getName().equals(str)) {
                            return (Field) accessible(field);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "field0", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                clsType = clsType.getSuperclass();
            } while (clsType != null);
            throw new ReflectException("NoSuchFieldException");
        }
        try {
            return clsType.getField(str);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.ref24.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            do {
                try {
                    return (Field) accessible(clsType.getDeclaredField(str));
                } catch (NoSuchFieldException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.com.uti1.ref24.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    clsType = clsType.getSuperclass();
                    if (clsType != null) {
                        throw new ReflectException(e2);
                    }
                }
            } while (clsType != null);
            throw new ReflectException(e2);
        }
    }

    private boolean isSimilarSignature(Method method, String str, Class<?>[] clsArr) {
        if (method.getName().equals(str) && match(method.getParameterTypes(), clsArr)) {
            return true;
        }
        return false;
    }

    public static Reflect on(Method method, Object obj, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            accessible(method);
            if (method.getReturnType() == Void.TYPE) {
                method.invoke(obj, objArr);
                return on(obj);
            }
            return on(method.invoke(obj, objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public Reflect call(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            return on(exactMethod(str, clsArr, objArr), this.object, objArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            try {
                return on(similarMethod(str, clsArr), this.object, objArr);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.uti1.ref24.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new ReflectException(e2);
            }
        }
    }

    public Method exactMethod(String str, Class<?>[] clsArr, Object... objArr) throws NoSuchMethodException, SecurityException {
        Class<?> clsType = type();
        try {
            return clsType.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.ref24.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            do {
                try {
                    return clsType.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.com.uti1.ref24.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    clsType = clsType.getSuperclass();
                }
            } while (clsType != null);
            for (Method method : type().getMethods()) {
                if (str.equals(method.getName())) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (Logger.debug()) {
                        for (int i = 0; i < parameterTypes.length; i++) {
                        }
                    }
                    if (parameterTypes != null && parameterTypes.length == clsArr.length) {
                        return method;
                    }
                }
            }
            throw new NoSuchMethodException();
        }
    }
}
