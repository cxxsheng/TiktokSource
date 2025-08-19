package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PublishAnchorRecommandResponse extends BaseResponse {

    @SerializedName("data")
    public final List<NetTrack> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PublishAnchorRecommandResponse) && Intrinsics.areEqual(this.a, ((PublishAnchorRecommandResponse) obj).a);
    }

    public final int hashCode() {
        List<NetTrack> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishAnchorRecommandResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NetTrack> getData() {
        return this.a;
    }

    public PublishAnchorRecommandResponse(List<NetTrack> list) {
        this.a = list;
    }
}
