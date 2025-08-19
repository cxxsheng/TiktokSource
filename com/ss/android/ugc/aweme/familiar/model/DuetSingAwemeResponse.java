package com.ss.android.ugc.aweme.familiar.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DuetSingAwemeResponse extends BaseResponse {

    @SerializedName("cursor")
    public final long a;

    @SerializedName("has_more")
    public final int b;

    @SerializedName("aweme_list")
    public final List<Object> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuetSingAwemeResponse)) {
            return false;
        }
        DuetSingAwemeResponse duetSingAwemeResponse = (DuetSingAwemeResponse) obj;
        return this.a == duetSingAwemeResponse.a && this.b == duetSingAwemeResponse.b && Intrinsics.areEqual(this.c, duetSingAwemeResponse.c);
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.b) * 31;
        List<Object> list = this.c;
        return i + (list == null ? 0 : list.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetSingAwemeResponse(cursor=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", awemes=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public DuetSingAwemeResponse() {
        this(0L, 0, null);
    }

    public DuetSingAwemeResponse(long j, int i, List<Object> list) {
        this.a = j;
        this.b = i;
        this.c = list;
    }
}
