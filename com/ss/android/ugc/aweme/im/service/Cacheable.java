package com.ss.android.ugc.aweme.im.service;

import X.C1017510cTa;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FUNCTION})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface Cacheable {
    public static final C1017510cTa Companion = new Object() { // from class: X.0cTa
    };

    int cacheTime();

    String desc() default "";
}
