package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FlexibleNativeCardData implements Serializable {

    @SerializedName("ab_values")
    public final Map<String, Object> abValues;

    @SerializedName("components")
    public final List<ComponentDataItem> components;

    @SerializedName("bff_ecom_scene_id")
    public final String ecSceneId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("instant_recommend_data")
    public final CommonData.InstantRecommendData instantRecommendData;

    @SerializedName("product")
    public final Product product;

    @SerializedName("absolute_common")
    public final ProductSpecialData specialData;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("wind_vane_data")
    public final CommonData.WindVaneEventData windVaneData;

    @SerializedName("wind_vane_params")
    public final String windVaneParams;

    public final FlexibleNativeCardData copy(List<ComponentDataItem> list, Product product, Extra extra, String str, CommonData.WindVaneEventData windVaneEventData, CommonData.InstantRecommendData instantRecommendData, Integer num, String str2, ProductSpecialData productSpecialData, Map<String, Object> map) {
        return new FlexibleNativeCardData(list, product, extra, str, windVaneEventData, instantRecommendData, num, str2, productSpecialData, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlexibleNativeCardData)) {
            return false;
        }
        FlexibleNativeCardData flexibleNativeCardData = (FlexibleNativeCardData) obj;
        return Intrinsics.areEqual(this.components, flexibleNativeCardData.components) && Intrinsics.areEqual(this.product, flexibleNativeCardData.product) && Intrinsics.areEqual(this.extra, flexibleNativeCardData.extra) && Intrinsics.areEqual(this.windVaneParams, flexibleNativeCardData.windVaneParams) && Intrinsics.areEqual(this.windVaneData, flexibleNativeCardData.windVaneData) && Intrinsics.areEqual(this.instantRecommendData, flexibleNativeCardData.instantRecommendData) && Intrinsics.areEqual(this.type, flexibleNativeCardData.type) && Intrinsics.areEqual(this.ecSceneId, flexibleNativeCardData.ecSceneId) && Intrinsics.areEqual(this.specialData, flexibleNativeCardData.specialData) && Intrinsics.areEqual(this.abValues, flexibleNativeCardData.abValues);
    }

    public int hashCode() {
        List<ComponentDataItem> list = this.components;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Product product = this.product;
        int iHashCode2 = (iHashCode + (product == null ? 0 : product.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode3 = (iHashCode2 + (extra == null ? 0 : extra.hashCode())) * 31;
        String str = this.windVaneParams;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        CommonData.WindVaneEventData windVaneEventData = this.windVaneData;
        int iHashCode5 = (iHashCode4 + (windVaneEventData == null ? 0 : windVaneEventData.hashCode())) * 31;
        CommonData.InstantRecommendData instantRecommendData = this.instantRecommendData;
        int iHashCode6 = (iHashCode5 + (instantRecommendData == null ? 0 : instantRecommendData.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.ecSceneId;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ProductSpecialData productSpecialData = this.specialData;
        int iHashCode9 = (iHashCode8 + (productSpecialData == null ? 0 : productSpecialData.hashCode())) * 31;
        Map<String, Object> map = this.abValues;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexibleNativeCardData(components=");
        sb.append(this.components);
        sb.append(", product=");
        sb.append(this.product);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", windVaneParams=");
        sb.append(this.windVaneParams);
        sb.append(", windVaneData=");
        sb.append(this.windVaneData);
        sb.append(", instantRecommendData=");
        sb.append(this.instantRecommendData);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", ecSceneId=");
        sb.append(this.ecSceneId);
        sb.append(", specialData=");
        sb.append(this.specialData);
        sb.append(", abValues=");
        sb.append(this.abValues);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getAbValues() {
        return this.abValues;
    }

    public final List<ComponentDataItem> getComponents() {
        return this.components;
    }

    public final String getEcSceneId() {
        return this.ecSceneId;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final CommonData.InstantRecommendData getInstantRecommendData() {
        return this.instantRecommendData;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final ProductSpecialData getSpecialData() {
        return this.specialData;
    }

    public final Integer getType() {
        return this.type;
    }

    public final CommonData.WindVaneEventData getWindVaneData() {
        return this.windVaneData;
    }

    public final String getWindVaneParams() {
        return this.windVaneParams;
    }

    public FlexibleNativeCardData() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public FlexibleNativeCardData(List<ComponentDataItem> list, Product product, Extra extra, String str, CommonData.WindVaneEventData windVaneEventData, CommonData.InstantRecommendData instantRecommendData, Integer num, String str2, ProductSpecialData productSpecialData, Map<String, Object> map) {
        this.components = list;
        this.product = product;
        this.extra = extra;
        this.windVaneParams = str;
        this.windVaneData = windVaneEventData;
        this.instantRecommendData = instantRecommendData;
        this.type = num;
        this.ecSceneId = str2;
        this.specialData = productSpecialData;
        this.abValues = map;
    }
}
