package com.ixigua.utility;

import X.C621702Nw;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class WeakReferenceWrapper {
    public static <T> T wrap(final T t2) {
        if (t2 == null) {
            return null;
        }
        try {
            Class<?> cls = t2.getClass();
            HashSet hashSet = new HashSet();
            C621702Nw.LIZ(cls, hashSet);
            Class[] clsArr = (Class[]) hashSet.toArray(new Class[0]);
            if (clsArr != null && clsArr.length > 0) {
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), clsArr, new InvocationHandler(t2) { // from class: X.02Nu
                    public final WeakReference<T> a;

                    {
                        this.a = new WeakReference<>(t2);
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        T t3 = this.a.get();
                        if (t3 == null) {
                            Class<?> returnType = method.getReturnType();
                            if (returnType == null) {
                                return null;
                            }
                            if (returnType != Boolean.TYPE && returnType != Boolean.class) {
                                if (returnType != Byte.TYPE && returnType != Byte.class) {
                                    if (returnType != Character.TYPE && returnType != Character.class) {
                                        if (returnType != Short.TYPE && returnType != Short.class) {
                                            if (returnType != Integer.TYPE && returnType != Integer.class) {
                                                if (returnType != Long.TYPE && returnType != Long.class) {
                                                    if (returnType != Float.TYPE && returnType != Float.class) {
                                                        if (returnType != Double.TYPE && returnType != Double.class) {
                                                            return null;
                                                        }
                                                        return Double.valueOf(0.0d);
                                                    }
                                                    return Float.valueOf(0.0f);
                                                }
                                                return 0L;
                                            }
                                            return 0;
                                        }
                                        return (short) 0;
                                    }
                                    return (char) 0;
                                }
                                return (byte) 0;
                            }
                            return Boolean.FALSE;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t3, objArr);
                    }
                });
            }
            return t2;
        } catch (Throwable unused) {
            return t2;
        }
    }
}
