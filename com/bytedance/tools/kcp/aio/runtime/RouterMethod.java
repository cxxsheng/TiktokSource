package com.bytedance.tools.kcp.aio.runtime;

import X.C1D7B;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FUNCTION})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes44.dex */
public @interface RouterMethod {
    public static final C1D7B Companion = new Object() { // from class: X.1D7B
    };

    String fallbackUrl();

    int type();
}
