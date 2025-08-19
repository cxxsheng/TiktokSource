package com.ss.android.ugc.aweme.legoImp.task;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BPEACustomException extends Exception {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BPEACustomException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
    }
}
