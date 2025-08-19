package com.bytedance.sdk.xbridge.cn.registry.core.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class IllegalOutputParamException extends XBridgeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IllegalOutputParamException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
