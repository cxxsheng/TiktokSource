package com.bytedance.tools.kcp.aio.runtime;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER})
/* loaded from: classes41.dex */
public @interface RpcParam {
    String paramName();
}
