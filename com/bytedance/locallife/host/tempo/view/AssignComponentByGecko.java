package com.bytedance.locallife.host.tempo.view;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes44.dex */
public @interface AssignComponentByGecko {
    String bundle();

    String channel();
}
