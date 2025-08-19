package com.bytedance.gamecp.cloudgame_impl.providerv2.base;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FUNCTION})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface CloudGameProviderMethodPriority {
    int priority() default 0;
}
