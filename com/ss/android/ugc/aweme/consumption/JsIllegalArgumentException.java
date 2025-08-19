package com.ss.android.ugc.aweme.consumption;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class JsIllegalArgumentException extends IllegalArgumentException {
    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public JsIllegalArgumentException(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
    }
}
