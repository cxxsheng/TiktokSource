package com.bytedance.android.shopping.anchorv4.voavhs.offerrecord;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4OfferRecordsMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4OfferRecordsBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final AnchorV4OfferRecordsMeta copy(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4OfferRecordsBusinessMeta anchorV4OfferRecordsBusinessMeta) {
        return new AnchorV4OfferRecordsMeta(linkedTreeMap, anchorV4OfferRecordsBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4OfferRecordsMeta)) {
            return false;
        }
        AnchorV4OfferRecordsMeta anchorV4OfferRecordsMeta = (AnchorV4OfferRecordsMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4OfferRecordsMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4OfferRecordsMeta.businessMeta);
    }

    public int hashCode() {
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        int iHashCode = (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode()) * 31;
        AnchorV4OfferRecordsBusinessMeta anchorV4OfferRecordsBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4OfferRecordsBusinessMeta != null ? anchorV4OfferRecordsBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4OfferRecordsMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4OfferRecordsBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4OfferRecordsMeta() {
        this(null, null);
    }

    public AnchorV4OfferRecordsMeta(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4OfferRecordsBusinessMeta anchorV4OfferRecordsBusinessMeta) {
        this.trackMeta = linkedTreeMap;
        this.businessMeta = anchorV4OfferRecordsBusinessMeta;
    }
}
