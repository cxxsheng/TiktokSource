package com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.geninfo;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FIELD})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes25.dex */
public @interface JSBError {
    String fieldName() default "";
}
