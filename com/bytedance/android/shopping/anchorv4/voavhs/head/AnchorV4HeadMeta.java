package com.bytedance.android.shopping.anchorv4.voavhs.head;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4HeadMeta implements Serializable {

    @SerializedName("business_meta")
    public final HeadBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final AnchorV4HeadMeta copy(HeadBusinessMeta headBusinessMeta, LinkedTreeMap<String, Object> linkedTreeMap) {
        return new AnchorV4HeadMeta(headBusinessMeta, linkedTreeMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4HeadMeta)) {
            return false;
        }
        AnchorV4HeadMeta anchorV4HeadMeta = (AnchorV4HeadMeta) obj;
        return Intrinsics.areEqual(this.businessMeta, anchorV4HeadMeta.businessMeta) && Intrinsics.areEqual(this.trackMeta, anchorV4HeadMeta.trackMeta);
    }

    public int hashCode() {
        HeadBusinessMeta headBusinessMeta = this.businessMeta;
        int iHashCode = (headBusinessMeta == null ? 0 : headBusinessMeta.hashCode()) * 31;
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        return iHashCode + (linkedTreeMap != null ? linkedTreeMap.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4HeadMeta(businessMeta=");
        sb.append(this.businessMeta);
        sb.append(", trackMeta=");
        sb.append(this.trackMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HeadBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4HeadMeta() {
        this(null, null);
    }

    public AnchorV4HeadMeta(HeadBusinessMeta headBusinessMeta, LinkedTreeMap<String, Object> linkedTreeMap) {
        this.businessMeta = headBusinessMeta;
        this.trackMeta = linkedTreeMap;
    }
}
