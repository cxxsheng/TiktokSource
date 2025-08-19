package com.dragon.reader.lib.exception;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class ReaderRuntimeException extends RuntimeException {
    public final int code;
    public final String error;

    public int getCode() {
        return this.code;
    }

    public String getError() {
        return this.error;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (TextUtils.isEmpty(message)) {
            return getError();
        }
        return message;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReaderRuntimeException{code=");
        sb.append(this.code);
        sb.append(", error='");
        sb.append(this.error);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ReaderRuntimeException(int i, String str) {
        this.code = i;
        this.error = str;
    }
}
