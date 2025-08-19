package com.bytedance.classroom.classroom_base.router.annotation;

import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FIELD})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface RouterIndicator {
    Class<? extends AbsClassroomRouterParam> clazz();
}
