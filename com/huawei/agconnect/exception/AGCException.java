package com.huawei.agconnect.exception;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public abstract class AGCException extends Exception {
    public int code;
    public String errMsg;

    public AGCException(String str, int i) {
        this.code = i;
        this.errMsg = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" code: ");
        sb.append(this.code);
        sb.append(" message: ");
        sb.append(this.errMsg);
        return StringBuilderCache.release(sb);
    }
}
