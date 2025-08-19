package com.ss.android.ugc.aweme.feed.recommenduser;

import X.C0A9G;
import X.C439301ga;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecUserCardResp extends BaseResponse {

    @SerializedName("user")
    public final List<C439301ga> a;

    @SerializedName("has_more")
    public final Boolean b;

    @SerializedName("followed_author")
    public final C0A9G c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecUserCardResp)) {
            return false;
        }
        RecUserCardResp recUserCardResp = (RecUserCardResp) obj;
        return Intrinsics.areEqual(this.a, recUserCardResp.a) && Intrinsics.areEqual(this.b, recUserCardResp.b) && Intrinsics.areEqual(this.c, recUserCardResp.c);
    }

    public final int hashCode() {
        List<C439301ga> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C0A9G c0a9g = this.c;
        return iHashCode2 + (c0a9g != null ? c0a9g.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecUserCardResp(items=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", followedAuthor=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasMore() {
        return this.b;
    }

    public final List<C439301ga> getItems() {
        return this.a;
    }

    public RecUserCardResp() {
        this(null, null, null);
    }

    public RecUserCardResp(List<C439301ga> list, Boolean bool, C0A9G c0a9g) {
        this.a = list;
        this.b = bool;
        this.c = c0a9g;
    }
}
