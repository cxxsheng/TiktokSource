package com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ErrorInfo {
    public final int LIZ;
    public String LIZIZ;

    public ErrorInfo(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = msg;
    }
}
