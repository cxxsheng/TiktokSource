package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FUNCTION})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes44.dex */
public @interface CheckStage {
    ImPushCheckStage value() default ImPushCheckStage.ALL;
}
