package com.bytedance.bdp.appbase.netapi.base;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ErrorInfo {
    public final int errCode;
    public boolean isServerErrCode;
    public final String msg;
    public Integer netCode;
    public String netMsg;
    public final String serverMsg;
    public Throwable tr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorInfo(int i, String msg) {
        this(i, msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public ErrorInfo(int i, String msg, String str) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errCode = i;
        this.msg = msg;
        this.serverMsg = str;
    }
}
