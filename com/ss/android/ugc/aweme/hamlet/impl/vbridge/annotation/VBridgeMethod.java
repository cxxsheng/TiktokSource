package com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation;

/* loaded from: classes35.dex */
public @interface VBridgeMethod {
    String callName() default "";

    boolean threading() default false;
}
