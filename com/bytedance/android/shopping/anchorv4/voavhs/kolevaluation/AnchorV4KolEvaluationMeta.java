package com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4KolEvaluationMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4KolEvaluationBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final AnchorV4KolEvaluationTrackMeta trackMeta;

    public final AnchorV4KolEvaluationMeta copy(AnchorV4KolEvaluationTrackMeta anchorV4KolEvaluationTrackMeta, AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta) {
        return new AnchorV4KolEvaluationMeta(anchorV4KolEvaluationTrackMeta, anchorV4KolEvaluationBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4KolEvaluationMeta)) {
            return false;
        }
        AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta = (AnchorV4KolEvaluationMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4KolEvaluationMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4KolEvaluationMeta.businessMeta);
    }

    public int hashCode() {
        AnchorV4KolEvaluationTrackMeta anchorV4KolEvaluationTrackMeta = this.trackMeta;
        int iHashCode = (anchorV4KolEvaluationTrackMeta == null ? 0 : anchorV4KolEvaluationTrackMeta.hashCode()) * 31;
        AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4KolEvaluationBusinessMeta != null ? anchorV4KolEvaluationBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4KolEvaluationMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4KolEvaluationBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final AnchorV4KolEvaluationTrackMeta getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4KolEvaluationMeta() {
        this(null, null);
    }

    public AnchorV4KolEvaluationMeta(AnchorV4KolEvaluationTrackMeta anchorV4KolEvaluationTrackMeta, AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta) {
        this.trackMeta = anchorV4KolEvaluationTrackMeta;
        this.businessMeta = anchorV4KolEvaluationBusinessMeta;
    }
}
