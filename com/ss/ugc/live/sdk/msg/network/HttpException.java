package com.ss.ugc.live.sdk.msg.network;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes44.dex */
public final class HttpException extends Exception {
    public final int code;
    public final String logId;

    public final int getCode() {
        return this.code;
    }

    public final String getLogId() {
        return this.logId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Http response is not success, code: ");
        sb.append(i);
        sb.append(", logId: ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
        this.code = i;
        this.logId = str;
    }
}
