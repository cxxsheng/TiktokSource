package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ShopAndStoreMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4ShopAndStoreBusinessMeta businessMeta;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;

    public final AnchorV4ShopAndStoreMeta copy(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4ShopAndStoreBusinessMeta anchorV4ShopAndStoreBusinessMeta) {
        return new AnchorV4ShopAndStoreMeta(linkedTreeMap, anchorV4ShopAndStoreBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ShopAndStoreMeta)) {
            return false;
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta = (AnchorV4ShopAndStoreMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4ShopAndStoreMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4ShopAndStoreMeta.businessMeta);
    }

    public int hashCode() {
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        int iHashCode = (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode()) * 31;
        AnchorV4ShopAndStoreBusinessMeta anchorV4ShopAndStoreBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4ShopAndStoreBusinessMeta != null ? anchorV4ShopAndStoreBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ShopAndStoreMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4ShopAndStoreBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4ShopAndStoreMeta() {
        this(null, null);
    }

    public AnchorV4ShopAndStoreMeta(LinkedTreeMap<String, Object> linkedTreeMap, AnchorV4ShopAndStoreBusinessMeta anchorV4ShopAndStoreBusinessMeta) {
        this.trackMeta = linkedTreeMap;
        this.businessMeta = anchorV4ShopAndStoreBusinessMeta;
    }
}
