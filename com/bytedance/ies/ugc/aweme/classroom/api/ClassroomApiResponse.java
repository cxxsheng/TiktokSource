package com.bytedance.ies.ugc.aweme.classroom.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ClassroomApiResponse<T> extends BaseResponse {

    @SerializedName("data")
    public final T data;

    public final ClassroomApiResponse<T> copy(T t2) {
        return new ClassroomApiResponse<>(t2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClassroomApiResponse) && Intrinsics.areEqual(this.data, ((ClassroomApiResponse) obj).data);
    }

    public int hashCode() {
        T t2 = this.data;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClassroomApiResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T getData() {
        return this.data;
    }

    public ClassroomApiResponse() {
        this(null);
    }

    public ClassroomApiResponse(T t2) {
        this.data = t2;
    }
}
