package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4BaseInfoBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final AnchorV4BaseInfoMeta copy(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4BaseInfoBusinessMeta anchorV4BaseInfoBusinessMeta) {
        return new AnchorV4BaseInfoMeta(linkedTreeMap, anchorV4BaseInfoBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4BaseInfoMeta)) {
            return false;
        }
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta = (AnchorV4BaseInfoMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4BaseInfoMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4BaseInfoMeta.businessMeta);
    }

    public int hashCode() {
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        int iHashCode = (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode()) * 31;
        AnchorV4BaseInfoBusinessMeta anchorV4BaseInfoBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4BaseInfoBusinessMeta != null ? anchorV4BaseInfoBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4BaseInfoMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4BaseInfoBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4BaseInfoMeta() {
        this(null, null);
    }

    public AnchorV4BaseInfoMeta(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4BaseInfoBusinessMeta anchorV4BaseInfoBusinessMeta) {
        this.trackMeta = linkedTreeMap;
        this.businessMeta = anchorV4BaseInfoBusinessMeta;
    }
}
