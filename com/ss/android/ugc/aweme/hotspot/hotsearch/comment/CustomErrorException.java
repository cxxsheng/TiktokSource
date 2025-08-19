package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomErrorException extends Throwable {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomErrorException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
    }
}
