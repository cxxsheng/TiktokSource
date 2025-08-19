package com.ss.android.ugc.aweme.im.share.sharelist.fetch;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShareSourceAttr {

    @SerializedName("mode")
    public final Integer LIZ;

    @SerializedName("can_retry")
    public final Boolean LIZIZ;

    @SerializedName("req_interval")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareSourceAttr)) {
            return false;
        }
        ShareSourceAttr shareSourceAttr = (ShareSourceAttr) obj;
        return Intrinsics.areEqual(this.LIZ, shareSourceAttr.LIZ) && Intrinsics.areEqual(this.LIZIZ, shareSourceAttr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, shareSourceAttr.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareSourceAttr(mode=");
        sb.append(this.LIZ);
        sb.append(", canRetry=");
        sb.append(this.LIZIZ);
        sb.append(", requestInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public ShareSourceAttr(Integer num, Boolean bool, Long l) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = l;
    }
}
