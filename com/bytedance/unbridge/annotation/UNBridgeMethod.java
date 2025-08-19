package com.bytedance.unbridge.annotation;

/* loaded from: classes35.dex */
public @interface UNBridgeMethod {
    String callName() default "";

    boolean mixCall() default false;

    boolean sync() default false;

    boolean threading() default false;
}
