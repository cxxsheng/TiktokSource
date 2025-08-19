package com.ss.android.ugc.aweme.im.service.netapi;

import X.C408980Fu1;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ResourceUrlResponse extends BaseResponse {

    @SerializedName("data")
    public final C408980Fu1 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ResourceUrlResponse) && Intrinsics.areEqual(this.a, ((ResourceUrlResponse) obj).a);
    }

    public final int hashCode() {
        C408980Fu1 c408980Fu1 = this.a;
        if (c408980Fu1 == null) {
            return 0;
        }
        return c408980Fu1.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceUrlResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C408980Fu1 LJJLIIIJLJLI() {
        return this.a;
    }

    public ResourceUrlResponse() {
        this(null);
    }

    public ResourceUrlResponse(C408980Fu1 c408980Fu1) {
        this.a = c408980Fu1;
    }
}
