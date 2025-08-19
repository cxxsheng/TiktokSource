package com.ss.android.ugc.aweme.qrcode.annotation;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes26.dex */
public @interface ScanHandler {
    String desc();

    boolean isDebug() default false;

    String owner();

    int priority();

    int regexFlag() default -1;

    String[] uri();
}
