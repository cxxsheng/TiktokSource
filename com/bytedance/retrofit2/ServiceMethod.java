package com.bytedance.retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public abstract class ServiceMethod<T> {
    public abstract T invoke(Object[] objArr);

    public static <T> ServiceMethod<T> parseAnnotations(Retrofit retrofit, Method method, RetrofitMetrics retrofitMetrics) {
        retrofitMetrics.createRequestFactoryStart();
        RequestFactory annotations = RequestFactory.parseAnnotations(retrofit, method, retrofitMetrics);
        retrofitMetrics.createRequestFactoryEnd();
        Type genericReturnType = method.getGenericReturnType();
        if (!Utils.hasUnresolvableType(genericReturnType)) {
            if (genericReturnType != Void.TYPE) {
                retrofitMetrics.createHttpServiceMethodStart();
                HttpServiceMethod annotations2 = HttpServiceMethod.parseAnnotations(retrofit, method, annotations);
                retrofitMetrics.createHttpServiceMethodEnd();
                return annotations2;
            }
            throw Utils.methodError(method, "Service methods cannot return void.", new Object[0]);
        }
        throw Utils.methodError(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }
}
