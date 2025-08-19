package com.ss.android.ugc.aweme.miniapp.anchor;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RecommendAnchorResp {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("recommend_anchor")
    public final List<AnchorPublishStruct> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendAnchorResp)) {
            return false;
        }
        RecommendAnchorResp recommendAnchorResp = (RecommendAnchorResp) obj;
        return this.LIZ == recommendAnchorResp.LIZ && Intrinsics.areEqual(this.LIZIZ, recommendAnchorResp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, recommendAnchorResp.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<AnchorPublishStruct> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendAnchorResp(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", recommendAnchorList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnchorPublishStruct> LIZ() {
        return this.LIZJ;
    }

    public RecommendAnchorResp(int i, String str, List<AnchorPublishStruct> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
