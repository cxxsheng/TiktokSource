package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InlineImageEventErrorDetail {
    public String errMsg;

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final void setErrMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errMsg = str;
    }

    public InlineImageEventErrorDetail(String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.errMsg = errMsg;
    }
}
