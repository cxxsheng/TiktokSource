package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4LogisticsAndCouponMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4LogisticsAndCouponBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final AnchorV4LogisticsAndCouponMeta copy(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4LogisticsAndCouponBusinessMeta anchorV4LogisticsAndCouponBusinessMeta) {
        return new AnchorV4LogisticsAndCouponMeta(linkedTreeMap, anchorV4LogisticsAndCouponBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4LogisticsAndCouponMeta)) {
            return false;
        }
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta = (AnchorV4LogisticsAndCouponMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4LogisticsAndCouponMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4LogisticsAndCouponMeta.businessMeta);
    }

    public int hashCode() {
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        int iHashCode = (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode()) * 31;
        AnchorV4LogisticsAndCouponBusinessMeta anchorV4LogisticsAndCouponBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4LogisticsAndCouponBusinessMeta != null ? anchorV4LogisticsAndCouponBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4LogisticsAndCouponMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4LogisticsAndCouponBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4LogisticsAndCouponMeta() {
        this(null, null);
    }

    public AnchorV4LogisticsAndCouponMeta(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4LogisticsAndCouponBusinessMeta anchorV4LogisticsAndCouponBusinessMeta) {
        this.trackMeta = linkedTreeMap;
        this.businessMeta = anchorV4LogisticsAndCouponBusinessMeta;
    }
}
