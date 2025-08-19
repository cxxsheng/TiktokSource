package com.ss.android.ugc.aweme.im.group.impl.open.schema.framework;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.PROPERTY, AnnotationTarget.FIELD})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes26.dex */
public @interface SchemaParam {
    String description();

    boolean isRequired();

    String key();

    String minVersion();
}
