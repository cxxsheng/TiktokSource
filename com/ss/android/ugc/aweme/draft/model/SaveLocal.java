package com.ss.android.ugc.aweme.draft.model;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FIELD})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface SaveLocal {
    String dbColumn() default "";

    String uniqueName();
}
