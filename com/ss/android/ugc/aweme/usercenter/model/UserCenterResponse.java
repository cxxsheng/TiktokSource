package com.ss.android.ugc.aweme.usercenter.model;

import X.C379670Enq;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserCenterResponse<T> implements Serializable {
    public static final C379670Enq Companion = new C379670Enq();
    public final T result;
    public boolean success;
    public final Throwable throwable;

    public final UserCenterResponse<T> copy(T t2, Throwable th) {
        return new UserCenterResponse<>(t2, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserCenterResponse)) {
            return false;
        }
        UserCenterResponse userCenterResponse = (UserCenterResponse) obj;
        return Intrinsics.areEqual(this.result, userCenterResponse.result) && Intrinsics.areEqual(this.throwable, userCenterResponse.throwable);
    }

    public int hashCode() {
        T t2 = this.result;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        Throwable th = this.throwable;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserCenterResponse(result=");
        sb.append(this.result);
        sb.append(", throwable=");
        sb.append(this.throwable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T getResult() {
        return this.result;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final boolean isSuccess() {
        return this.success;
    }

    public UserCenterResponse(T t2, Throwable th) {
        this.result = t2;
        this.throwable = th;
    }
}
