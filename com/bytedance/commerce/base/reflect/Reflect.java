package com.bytedance.commerce.base.reflect;

import X.C02PH;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.commerce.base.reflect.Reflect;
import com.bytedance.commerce.base.reflect.ReflectException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Reflect {
    public final Object object;
    public final Class<?> type;

    public <T> T get() {
        return (T) this.object;
    }

    public Class<?> type() {
        return this.type;
    }

    public Reflect create() {
        return create(new Object[0]);
    }

    public int hashCode() {
        return this.object.hashCode();
    }

    public String toString() {
        return String.valueOf(this.object);
    }

    public Map<String, Reflect> fields() {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Class<?> clsType = type();
        do {
            for (Field field : clsType.getDeclaredFields()) {
                if (this.type != this.object) {
                    z = true;
                } else {
                    z = false;
                }
                if (z ^ Modifier.isStatic(field.getModifiers())) {
                    String name = field.getName();
                    if (!linkedHashMap.containsKey(name)) {
                        linkedHashMap.put(name, field(name));
                    }
                }
            }
            clsType = clsType.getSuperclass();
        } while (clsType != null);
        return linkedHashMap;
    }

    public Reflect(Class<?> cls) {
        this(cls, cls);
    }

    public static Reflect onClass(Class<?> cls) {
        return new Reflect(cls);
    }

    public <P> P as(Class<P> cls) {
        return (P) as(cls, new Class[0]);
    }

    public Reflect call(String str) {
        return call(str, new Object[0]);
    }

    public static Reflect on(Object obj) {
        Class<?> cls;
        if (obj == null) {
            cls = Object.class;
        } else {
            cls = obj.getClass();
        }
        return new Reflect(cls, obj);
    }

    public static Object unwrap(Object obj) {
        if (obj instanceof Reflect) {
            return ((Reflect) obj).get();
        }
        return obj;
    }

    public <T> T get(String str) {
        return (T) field(str).get();
    }

    public static Class<?> forName(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "fona", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public static Reflect onClass(String str) {
        return onClass(forName(str));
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
                cls = C02PH.class;
            } else {
                cls = obj.getClass();
            }
            clsArr[i] = cls;
        }
        return clsArr;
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

    private Field field0(String str) {
        Class<?> clsType = type();
        try {
            return (Field) accessible(clsType.getField(str));
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            do {
                try {
                    return (Field) accessible(clsType.getDeclaredField(str));
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.com2.ba.ref24.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    clsType = clsType.getSuperclass();
                }
            } while (clsType != null);
            throw new ReflectException(e);
        }
    }

    public static String property(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            return str.toLowerCase();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, 1).toLowerCase());
        sb.append(str.substring(1));
        return StringBuilderCache.release(sb);
    }

    public Reflect field(String str) {
        try {
            Field fieldField0 = field0(str);
            return on(fieldField0.getType(), fieldField0.get(this.object));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "field", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public static <T> T initValue(Class<T> cls) {
        if (cls == Boolean.TYPE) {
            return (T) Boolean.FALSE;
        }
        if (cls == Byte.TYPE) {
            return (T) (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (T) (short) 0;
        }
        if (cls == Integer.TYPE) {
            return (T) 0;
        }
        if (cls == Long.TYPE) {
            return (T) 0L;
        }
        if (cls == Double.TYPE) {
            return (T) Double.valueOf(0.0d);
        }
        if (cls == Float.TYPE) {
            return (T) Float.valueOf(0.0f);
        }
        if (cls == Character.TYPE) {
            return (T) (char) 0;
        }
        return null;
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
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "c", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            for (Constructor<?> constructor : type().getDeclaredConstructors()) {
                if (match(constructor.getParameterTypes(), clsArrTypes)) {
                    return on(constructor, objArr);
                }
            }
            throw new ReflectException(e);
        }
    }

    public Reflect(Class<?> cls, Object obj) {
        this.type = cls;
        this.object = obj;
    }

    public static Reflect on(Class<?> cls, Object obj) {
        return new Reflect(cls, obj);
    }

    public static Reflect onClass(String str, ClassLoader classLoader) {
        return onClass(forName(str, classLoader));
    }

    public <P> P as(Class<P> cls, Class<?>... clsArr) {
        final boolean z = this.object instanceof Map;
        InvocationHandler invocationHandler = new InvocationHandler() { // from class: X.02PG
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                int length;
                String name = method.getName();
                try {
                    Reflect reflect = this.b;
                    return Reflect.on(reflect.type, reflect.object).call(name, objArr).get();
                } catch (ReflectException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect$1", "inv1", "com/bytedance/commerce/base/reflect/ReflectException", ProfileManager.VERSION);
                    if (z) {
                        Map map = (Map) this.b.object;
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
        };
        Class[] clsArr2 = new Class[clsArr.length + 1];
        clsArr2[0] = cls;
        System.arraycopy(clsArr, 0, clsArr2, 1, clsArr.length);
        return (P) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), clsArr2, invocationHandler);
    }

    private Method exactMethod(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsType = type();
        try {
            return clsType.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            do {
                try {
                    return clsType.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.com2.ba.ref24.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    clsType = clsType.getSuperclass();
                }
            } while (clsType != null);
            throw new NoSuchMethodException();
        }
    }

    public static Class<?> forName(String str, ClassLoader classLoader) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, classLoader);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "fona", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    private boolean match(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != C02PH.class) {
                Class<?> clsWrapper = wrapper(clsArr[i]);
                Class<?> clsWrapper2 = wrapper(clsArr2[i]);
                if (clsWrapper == null || clsWrapper2 == null || !clsWrapper.isAssignableFrom(clsWrapper2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Reflect on(Constructor<?> constructor, Object... objArr) {
        try {
            return on(constructor.getDeclaringClass(), ((Constructor) accessible(constructor)).newInstance(objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public Reflect call(String str, Object... objArr) {
        Class<?>[] clsArrTypes = types(objArr);
        try {
            return on(exactMethod(str, clsArrTypes), this.object, objArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            try {
                return on(similarMethod(str, clsArrTypes), this.object, objArr);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com2.ba.ref24.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new ReflectException(e2);
            }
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

    public Reflect set(String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field fieldField0 = field0(str);
            if ((fieldField0.getModifiers() & 16) == 16) {
                try {
                    Field declaredField = Field.class.getDeclaredField("modifiers");
                    declaredField.setAccessible(true);
                    declaredField.setInt(fieldField0, fieldField0.getModifiers() & (-17));
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "se", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                }
            }
            fieldField0.set(this.object, unwrap(obj));
            return this;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com2.ba.ref24.Reflect", "se", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e2);
        }
    }

    private boolean isSimilarSignature(Method method, String str, Class<?>[] clsArr) {
        if (method.getName().equals(str) && match(method.getParameterTypes(), clsArr)) {
            return true;
        }
        return false;
    }

    public static Reflect on(Method method, Object obj, Object... objArr) {
        try {
            accessible(method);
            if (method.getReturnType() == Void.TYPE) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
                return on(obj);
            }
            return on(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.ref24.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }
}
