package com.bytedance.caijing.sdk.infra.base.core.support;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJResult<T> {
    public static final Companion Companion = new Companion();
    public final int code;
    public final T data;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean isSuccess() {
        int i = this.code;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJResult(code=");
        sb.append(this.code);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append("', data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final <V> CJResult<V> success(V v) {
            return new CJResult<>(1, "", v);
        }

        public final <V> CJResult<V> fail(int i, String errMsg, V v) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            return new CJResult<>(i, errMsg, v);
        }
    }

    public CJResult(int i, String msg, T t2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.data = t2;
    }
}
