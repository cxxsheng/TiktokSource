package com.ss.android.ugc.aweme.consumption;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class ConsumptionIllegalArgumentException extends IllegalArgumentException {
    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public ConsumptionIllegalArgumentException(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
    }
}
