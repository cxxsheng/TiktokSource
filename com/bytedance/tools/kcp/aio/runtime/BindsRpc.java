package com.bytedance.tools.kcp.aio.runtime;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FUNCTION, AnnotationTarget.FIELD})
/* loaded from: classes26.dex */
public @interface BindsRpc {
    String rpcName();
}
