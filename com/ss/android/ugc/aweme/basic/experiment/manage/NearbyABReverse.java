package com.ss.android.ugc.aweme.basic.experiment.manage;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface NearbyABReverse {
    NearbyReverseGroup[] reverseGroup();
}
