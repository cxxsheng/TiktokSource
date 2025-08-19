package com.bytedance.locallife.aweme.groupon.container.impl.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HomepageRuntimeException extends RuntimeException {
    public final String msg;
    public final int statusCode;

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public HomepageRuntimeException(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.statusCode = i;
        this.msg = msg;
    }
}
