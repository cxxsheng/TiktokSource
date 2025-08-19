package com.ss.android.ugc.aweme.miniluna.base;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes24.dex */
public abstract class BaseLunaError extends RuntimeException {
    public final int errorCode;
    public final String msg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode: ");
        sb.append(this.errorCode);
        sb.append(", msg: ");
        sb.append(this.msg);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        BaseLunaError baseLunaError;
        if (obj instanceof BaseLunaError) {
            baseLunaError = (BaseLunaError) obj;
        } else {
            baseLunaError = null;
        }
        if (baseLunaError == null || this.errorCode != baseLunaError.errorCode) {
            return false;
        }
        return true;
    }

    public BaseLunaError(int i, String str, Throwable th) {
        super(str, th);
        this.errorCode = i;
        this.msg = str;
    }
}
