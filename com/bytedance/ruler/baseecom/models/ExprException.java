package com.bytedance.ruler.baseecom.models;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class ExprException extends Exception {
    public final int errorCode;
    public final String errorMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExprException(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        sb.append(" message: ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
        this.errorCode = i;
        this.errorMsg = str;
    }
}
