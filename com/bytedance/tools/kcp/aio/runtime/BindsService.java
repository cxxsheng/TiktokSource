package com.bytedance.tools.kcp.aio.runtime;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
/* loaded from: classes41.dex */
public @interface BindsService {
    String serviceFullName();
}
