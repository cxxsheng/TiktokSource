package com.ss.android.ugc.aweme.im.sdk.live.model;

import X.C364801Nb;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CheckAliveResponse extends BaseResponse {

    @SerializedName("data")
    public final List<C364801Nb> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CheckAliveResponse) && Intrinsics.areEqual(this.a, ((CheckAliveResponse) obj).a);
    }

    public final int hashCode() {
        List<C364801Nb> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckAliveResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C364801Nb> getData() {
        return this.a;
    }

    public CheckAliveResponse() {
        this(null);
    }

    public CheckAliveResponse(List<C364801Nb> list) {
        this.a = list;
    }
}
