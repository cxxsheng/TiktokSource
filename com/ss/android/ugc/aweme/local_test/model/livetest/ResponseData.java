package com.ss.android.ugc.aweme.local_test.model.livetest;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ResponseData<T> {
    public int code;
    public T data;
    public boolean isSuccess;

    public final ResponseData<T> copy(int i, T t2, boolean z) {
        return new ResponseData<>(i, t2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseData)) {
            return false;
        }
        ResponseData responseData = (ResponseData) obj;
        return this.code == responseData.code && Intrinsics.areEqual(this.data, responseData.data) && this.isSuccess == responseData.isSuccess;
    }

    public int hashCode() {
        int i = this.code * 31;
        T t2 = this.data;
        return ((i + (t2 == null ? 0 : t2.hashCode())) * 31) + (this.isSuccess ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseData(code=");
        sb.append(this.code);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", isSuccess=");
        sb.append(this.isSuccess);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(T t2) {
        this.data = t2;
    }

    public final void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public ResponseData(int i, T t2, boolean z) {
        this.code = i;
        this.data = t2;
        this.isSuccess = z;
    }
}
