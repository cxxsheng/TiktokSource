package com.bytedance.commerce.base.reflect;

/* loaded from: classes.dex */
public class ReflectException extends RuntimeException {
    public static final long serialVersionUID = -6213149635297151442L;

    public ReflectException() {
    }

    public ReflectException(Throwable th) {
        super(th);
    }

    public ReflectException(String str) {
        super(str);
    }

    public ReflectException(String str, Throwable th) {
        super(str, th);
    }
}
