package com.bytedance.sdk.xbridge.cn.registry.core.annotation;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.PROPERTY, AnnotationTarget.PROPERTY_SETTER, AnnotationTarget.PROPERTY_GETTER})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes26.dex */
public @interface XBridgeIntEnum {
    int[] option();
}
