package com.bytedance.android.xr.monitor;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcInvalidException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrtcInvalidException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
