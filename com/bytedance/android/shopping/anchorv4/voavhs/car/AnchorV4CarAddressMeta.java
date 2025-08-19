package com.bytedance.android.shopping.anchorv4.voavhs.car;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CarAddressMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4CarAddressBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final AnchorV4CarAddressMeta copy(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4CarAddressBusinessMeta anchorV4CarAddressBusinessMeta) {
        return new AnchorV4CarAddressMeta(linkedTreeMap, anchorV4CarAddressBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CarAddressMeta)) {
            return false;
        }
        AnchorV4CarAddressMeta anchorV4CarAddressMeta = (AnchorV4CarAddressMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4CarAddressMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4CarAddressMeta.businessMeta);
    }

    public int hashCode() {
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        int iHashCode = (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode()) * 31;
        AnchorV4CarAddressBusinessMeta anchorV4CarAddressBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4CarAddressBusinessMeta != null ? anchorV4CarAddressBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CarAddressMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4CarAddressBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4CarAddressMeta() {
        this(null, null);
    }

    public AnchorV4CarAddressMeta(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4CarAddressBusinessMeta anchorV4CarAddressBusinessMeta) {
        this.trackMeta = linkedTreeMap;
        this.businessMeta = anchorV4CarAddressBusinessMeta;
    }
}
