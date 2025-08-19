package com.bytedance.applog.priority;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class PriorityHttpResponse {
    public final int code;
    public final String data;
    public final String errMsg;

    public int getCode() {
        return this.code;
    }

    public String getData() {
        return this.data;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(this.code);
        sb.append(", errMsg: ");
        sb.append(this.errMsg);
        sb.append(", data: ");
        sb.append(this.data);
        return StringBuilderCache.release(sb);
    }

    public PriorityHttpResponse(int i, String str, String str2) {
        this.code = i;
        this.errMsg = str;
        this.data = str2;
    }
}
