package com.bytedance.objectcontainer;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes39.dex */
public abstract class TypeCapture<T> {
    public final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }
        throw new IllegalArgumentException(TypeToken.format("%s isn't parameterized", genericSuperclass));
    }
}
