package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import X.C324040CgJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CommentMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4CommentBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final C324040CgJ trackMeta;

    public final AnchorV4CommentMeta copy(C324040CgJ c324040CgJ, AnchorV4CommentBusinessMeta anchorV4CommentBusinessMeta) {
        return new AnchorV4CommentMeta(c324040CgJ, anchorV4CommentBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CommentMeta)) {
            return false;
        }
        AnchorV4CommentMeta anchorV4CommentMeta = (AnchorV4CommentMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4CommentMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4CommentMeta.businessMeta);
    }

    public int hashCode() {
        C324040CgJ c324040CgJ = this.trackMeta;
        int iHashCode = (c324040CgJ == null ? 0 : c324040CgJ.hashCode()) * 31;
        AnchorV4CommentBusinessMeta anchorV4CommentBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4CommentBusinessMeta != null ? anchorV4CommentBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CommentMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4CommentBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final C324040CgJ getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4CommentMeta() {
        this(null, null);
    }

    public AnchorV4CommentMeta(C324040CgJ c324040CgJ, AnchorV4CommentBusinessMeta anchorV4CommentBusinessMeta) {
        this.trackMeta = c324040CgJ;
        this.businessMeta = anchorV4CommentBusinessMeta;
    }
}
