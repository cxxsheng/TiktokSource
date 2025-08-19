package com.bytedance.android.xr.business.helper.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OpenApiResponse<T> {
    public final int code;
    public final T data;
    public final String msg;

    public final OpenApiResponse<T> copy(int i, String msg, T t2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new OpenApiResponse<>(i, msg, t2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenApiResponse)) {
            return false;
        }
        OpenApiResponse openApiResponse = (OpenApiResponse) obj;
        return this.code == openApiResponse.code && Intrinsics.areEqual(this.msg, openApiResponse.msg) && Intrinsics.areEqual(this.data, openApiResponse.data);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.msg.hashCode()) * 31;
        T t2 = this.data;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenApiResponse(code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public OpenApiResponse(int i, String msg, T t2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.data = t2;
    }
}
