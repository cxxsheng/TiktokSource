package com.bytedance.ies.popviewmanager;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes26.dex */
public @interface PopViewOwner {
    String[] backups() default {};

    String owner();
}
