package com.ss.android.ugc.aweme.qrcode.annotation;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes25.dex */
public @interface ScanFragment {
    String desc();

    String owner();

    int priority();
}
