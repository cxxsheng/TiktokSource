package com.bytedance.retrofit2.http;

/* loaded from: classes35.dex */
public @interface HTTP {
    boolean hasBody() default false;

    String method();

    String path() default "";
}
