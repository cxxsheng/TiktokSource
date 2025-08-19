package com.bytedance.bdp.appbase.netapi.base;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RespParamError extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RespParamError(String msg) {
        super(msg, null, false, false);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
