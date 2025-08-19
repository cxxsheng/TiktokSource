package com.ss.android.ugc.aweme.socialrelation.model;

import X.C382550EsU;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SRException extends RuntimeException {
    public static final C382550EsU Companion = new C382550EsU();
    public final int apiCode;
    public final int code;
    public final String msg;

    public final SRException copy(int i, int i2, String str) {
        return new SRException(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SRException)) {
            return false;
        }
        SRException sRException = (SRException) obj;
        return this.code == sRException.code && this.apiCode == sRException.apiCode && Intrinsics.areEqual(this.msg, sRException.msg);
    }

    public int hashCode() {
        int i = ((this.code * 31) + this.apiCode) * 31;
        String str = this.msg;
        return i + (str == null ? 0 : str.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SRException(code=");
        sb.append(this.code);
        sb.append(", apiCode=");
        sb.append(this.apiCode);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getApiCode() {
        return this.apiCode;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public SRException(int i, int i2, String str) {
        this.code = i;
        this.apiCode = i2;
        this.msg = str;
    }
}
