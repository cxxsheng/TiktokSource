package com.ss.android.ugc.aweme.live.model;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class GroupPurchaseCardNearStoreInfo implements Serializable {

    @SerializedName("distance_text")
    public String distanceText;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_total_text")
    public String poiTotalText;

    @SerializedName("is_show_distant_module")
    public String isShowDistantModule = "0";

    @SerializedName("distant_km")
    public String distantKm = GeckoXAdapter.INVALID_BUCKET_ID;

    @SerializedName("applicable_store")
    public String applicableStore = GeckoXAdapter.INVALID_BUCKET_ID;

    @SerializedName("is_store_name_show")
    public String isStoreNameShow = "0";

    @SerializedName("distance_info_type")
    public String distanceInfoType = "";

    @SerializedName("poi_total_type")
    public String poiTotalType = "";

    @SerializedName("delivery_time")
    public String deliveryTime = "";

    public final String getApplicableStore() {
        return this.applicableStore;
    }

    public final String getDeliveryTime() {
        return this.deliveryTime;
    }

    public final String getDistanceInfoType() {
        return this.distanceInfoType;
    }

    public final String getDistanceText() {
        return this.distanceText;
    }

    public final String getDistantKm() {
        return this.distantKm;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiTotalText() {
        return this.poiTotalText;
    }

    public final String getPoiTotalType() {
        return this.poiTotalType;
    }

    public final String isShowDistantModule() {
        return this.isShowDistantModule;
    }

    public final String isStoreNameShow() {
        return this.isStoreNameShow;
    }

    public final void setApplicableStore(String str) {
        this.applicableStore = str;
    }

    public final void setDeliveryTime(String str) {
        this.deliveryTime = str;
    }

    public final void setDistanceInfoType(String str) {
        this.distanceInfoType = str;
    }

    public final void setDistanceText(String str) {
        this.distanceText = str;
    }

    public final void setDistantKm(String str) {
        this.distantKm = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiTotalText(String str) {
        this.poiTotalText = str;
    }

    public final void setPoiTotalType(String str) {
        this.poiTotalType = str;
    }

    public final void setShowDistantModule(String str) {
        this.isShowDistantModule = str;
    }

    public final void setStoreNameShow(String str) {
        this.isStoreNameShow = str;
    }
}
