package com.bytedance.unbridge.annotation;

/* loaded from: classes35.dex */
public @interface UNBridgeParam {
    boolean optional() default false;

    String value() default "";
}
