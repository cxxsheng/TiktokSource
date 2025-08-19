package com.ss.android.ugc.aweme.framework.services;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class DynamicProxy {
    public static <T> T get(Class<?> cls) {
        if (cls != null && cls.isInterface()) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.ss.android.ugc.aweme.framework.services.DynamicProxy.1
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    if (method.getDeclaringClass() == Object.class) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, objArr);
                    }
                    Class<?> returnType = method.getReturnType();
                    if (returnType.isPrimitive()) {
                        return Defaults.defaultValue(returnType);
                    }
                    return method.getDefaultValue();
                }
            });
        }
        return null;
    }
}
