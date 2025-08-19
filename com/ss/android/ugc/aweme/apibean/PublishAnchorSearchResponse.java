package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PublishAnchorSearchResponse extends BaseResponse {

    @SerializedName("cursor")
    public final Long a;

    @SerializedName("has_more")
    public final Boolean b;

    @SerializedName("data")
    public final List<NetTrack> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishAnchorSearchResponse)) {
            return false;
        }
        PublishAnchorSearchResponse publishAnchorSearchResponse = (PublishAnchorSearchResponse) obj;
        return Intrinsics.areEqual(this.a, publishAnchorSearchResponse.a) && Intrinsics.areEqual(this.b, publishAnchorSearchResponse.b) && Intrinsics.areEqual(this.c, publishAnchorSearchResponse.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<NetTrack> list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishAnchorSearchResponse(cursor=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", data=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCursor() {
        return this.a;
    }

    public final List<NetTrack> getData() {
        return this.c;
    }

    public final Boolean getHasMore() {
        return this.b;
    }

    public PublishAnchorSearchResponse(Long l, Boolean bool, List<NetTrack> list) {
        this.a = l;
        this.b = bool;
        this.c = list;
    }
}
