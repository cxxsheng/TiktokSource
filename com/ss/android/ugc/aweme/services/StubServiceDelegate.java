package com.ss.android.ugc.aweme.services;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class StubServiceDelegate implements InvocationHandler {
    public static final Companion Companion = new Companion();

    /* loaded from: classes5.dex */
    public static final class Companion {
        public final <T> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new StubServiceDelegate());
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] objArr) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        Class<?> returnType = method.getReturnType();
        if (returnType.isAssignableFrom(Void.class) || Intrinsics.areEqual(returnType.getName(), "void")) {
            return null;
        }
        Class<?> cls = Integer.TYPE;
        if (!returnType.isAssignableFrom(cls) && !returnType.isAssignableFrom(cls)) {
            if (!returnType.isAssignableFrom(Boolean.class) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Boolean") && !returnType.isAssignableFrom(Boolean.TYPE)) {
                if (!returnType.isAssignableFrom(String.class) && !Intrinsics.areEqual(returnType.getName(), "java.lang.String")) {
                    Class<?> cls2 = Float.TYPE;
                    if (!returnType.isAssignableFrom(cls2) && !returnType.isAssignableFrom(cls2) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Float")) {
                        Class<?> cls3 = Long.TYPE;
                        if (!returnType.isAssignableFrom(cls3) && !returnType.isAssignableFrom(cls3) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Long")) {
                            if (!returnType.isInterface()) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(returnType.getClassLoader(), new Class[]{returnType}, this);
                        }
                        return 0L;
                    }
                    return Float.valueOf(0.0f);
                }
                return "";
            }
            return Boolean.FALSE;
        }
        return 0;
    }
}
