package com.ss.android.ugc.aweme.consumption;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ContentFilteredException extends Exception {
    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public ContentFilteredException(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
    }
}
