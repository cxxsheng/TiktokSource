package com.bytedance.ott.sourceui.api.plugin.loader;

import com.bytedance.ott.sourceui.api.plugin.view.base.CastPluginLoadAction;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FUNCTION})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes44.dex */
public @interface CastApiMethod {
    CastMethodCallAction callAction() default CastMethodCallAction.DEFAULT;

    DefaultValueWith defaultValue() default @DefaultValueWith;

    CastPluginLoadAction loadAction() default CastPluginLoadAction.DEFAULT;

    boolean showLoadingDialog() default false;
}
