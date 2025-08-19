package com.ss.android.ugc.aweme.usercenter.internal.debug;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FIELD})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface EntityColumn {
    int index() default 0;

    boolean isEncrypted() default false;

    String name();
}
