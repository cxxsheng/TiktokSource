package com.bytedance.sdk.bridge.annotation;

/* loaded from: classes26.dex */
public @interface BridgeMethod {
    String privilege() default "protected";

    String sync() default "ASYNC";

    String value();
}
