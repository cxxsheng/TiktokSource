package com.bytedance.android.shopping.anchorv4.voavhs.car;

import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CarAddressBusinessMeta implements Serializable {

    @SerializedName("link_url")
    public final String linkUrl;

    @SerializedName("poi_info")
    public final SkuPoiInfo poiInfo;

    @SerializedName("selected_shop_id")
    public final String selectedShopId;

    public final AnchorV4CarAddressBusinessMeta copy(String str, String str2, SkuPoiInfo skuPoiInfo) {
        return new AnchorV4CarAddressBusinessMeta(str, str2, skuPoiInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CarAddressBusinessMeta)) {
            return false;
        }
        AnchorV4CarAddressBusinessMeta anchorV4CarAddressBusinessMeta = (AnchorV4CarAddressBusinessMeta) obj;
        return Intrinsics.areEqual(this.linkUrl, anchorV4CarAddressBusinessMeta.linkUrl) && Intrinsics.areEqual(this.selectedShopId, anchorV4CarAddressBusinessMeta.selectedShopId) && Intrinsics.areEqual(this.poiInfo, anchorV4CarAddressBusinessMeta.poiInfo);
    }

    public int hashCode() {
        String str = this.linkUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectedShopId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SkuPoiInfo skuPoiInfo = this.poiInfo;
        return iHashCode2 + (skuPoiInfo != null ? skuPoiInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CarAddressBusinessMeta(linkUrl=");
        sb.append(this.linkUrl);
        sb.append(", selectedShopId=");
        sb.append(this.selectedShopId);
        sb.append(", poiInfo=");
        sb.append(this.poiInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final SkuPoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final String getSelectedShopId() {
        return this.selectedShopId;
    }

    public AnchorV4CarAddressBusinessMeta() {
        this(null, null, null);
    }

    public AnchorV4CarAddressBusinessMeta(String str, String str2, SkuPoiInfo skuPoiInfo) {
        this.linkUrl = str;
        this.selectedShopId = str2;
        this.poiInfo = skuPoiInfo;
    }
}
