package com.bytedance.sdk.xbridge.cn.registry.core.annotation;

import X.C405801bB;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes26.dex */
public @interface XBridgeParamField {
    XBridgeDefaultValue defaultValue() default @XBridgeDefaultValue;

    boolean isEnum() default false;

    boolean isGetter() default true;

    String keyPath() default "";

    Class<? extends XBaseModel> nestedClassType() default C405801bB.class;

    Class<? extends Object> primitiveClassType() default Object.class;

    boolean required() default false;
}
