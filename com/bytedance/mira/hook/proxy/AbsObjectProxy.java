package com.bytedance.mira.hook.proxy;

import X.AbstractC457690HqO;
import X.InterfaceC457710HqQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class AbsObjectProxy implements InvocationHandler, InterfaceC457710HqQ {
    public static final HashMap<String, AbstractC457690HqO> d = new HashMap<>();
    public static final Map<Class<?>, Class<?>> e;
    public final boolean a = true;
    public boolean b;
    public Object c;

    public boolean LIZ(Method method) {
        return true;
    }

    public Object getTarget() {
        return this.c;
    }

    static {
        HashMap map = new HashMap();
        e = map;
        map.put(Boolean.class, Boolean.TYPE);
        map.put(Byte.class, Byte.TYPE);
        map.put(Character.class, Character.TYPE);
        map.put(Short.class, Short.TYPE);
        map.put(Integer.class, Integer.TYPE);
        map.put(Long.class, Long.TYPE);
        map.put(Double.class, Double.TYPE);
        map.put(Float.class, Float.TYPE);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws SecurityException {
        Object objLIZ;
        if (this.b) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            if (!this.a) {
                return method.invoke(this.c, objArr);
            }
            AbstractC457690HqO abstractC457690HqO = d.get(method.getName());
            if (abstractC457690HqO != null) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("<< ");
                    sb.append(method.getName());
                    MiraLogger.LIZLLL("AbsObjectProxy", StringBuilderCache.release(sb));
                    abstractC457690HqO.LIZIZ(this.c, method, objArr);
                } catch (Throwable th) {
                    MiraLogger.LIZIZ("AbsObjectProxy", "<< failed.", th);
                }
            }
            try {
                MiraLogger.LIZLLL("AbsObjectProxy", "invoke " + method.getName());
                objLIZ = method.invoke(this.c, objArr);
            } catch (Throwable th2) {
                if (LIZ(method)) {
                    MiraLogger.LIZIZ("AbsObjectProxy", "invoke failed.", th2);
                    objLIZ = null;
                } else {
                    throw new RuntimeException(th2);
                }
            }
            if (abstractC457690HqO != null) {
                try {
                    MiraLogger.LIZLLL("AbsObjectProxy", ">> " + method.getName());
                    objLIZ = abstractC457690HqO.LIZ(method, objArr, objLIZ);
                } catch (Throwable th3) {
                    MiraLogger.LIZIZ("AbsObjectProxy", ">> failed.", th3);
                }
            }
            if (objLIZ != null) {
                return objLIZ;
            }
            Class<?> returnType = method.getReturnType();
            boolean zIsPrimitive = returnType.isPrimitive();
            Object obj2 = returnType;
            if (!zIsPrimitive) {
                Object obj3 = ((HashMap) e).get(returnType);
                obj2 = obj3;
                if (obj3 == null) {
                    return null;
                }
            }
            if (obj2 == Boolean.TYPE) {
                return Boolean.FALSE;
            }
            if (obj2 == Void.TYPE) {
                return new Object();
            }
            return 0;
        }
        throw new IllegalStateException("setTarget must be invoked before this invoke");
    }
}
