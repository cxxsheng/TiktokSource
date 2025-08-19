package com.ss.ugc.live.sdk.msg.uplink;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UplinkException extends RuntimeException {
    public final String logId;
    public final int statusCode;

    public final String getLogId() {
        return this.logId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UplinkException(int i, String message, Exception exc, String str) {
        super(message, exc);
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i;
        this.logId = str;
    }
}
