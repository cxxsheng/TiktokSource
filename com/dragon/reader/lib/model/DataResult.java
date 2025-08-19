package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class DataResult<T> {
    public final T data;
    public final Throwable throwable;

    public boolean isSuccess() {
        if (this.throwable == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{, data=");
        sb.append(this.data);
        sb.append(", throwable=");
        Throwable th = this.throwable;
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public DataResult(T t2, Throwable th) {
        this.data = t2;
        this.throwable = th;
    }
}
