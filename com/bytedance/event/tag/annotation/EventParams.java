package com.bytedance.event.tag.annotation;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes44.dex */
public @interface EventParams {
    String name() default "";

    boolean optional() default false;
}
