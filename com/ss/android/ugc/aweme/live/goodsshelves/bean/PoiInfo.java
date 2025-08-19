package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PoiInfo implements Serializable {

    @SerializedName("city_numbers")
    public int cityNumbers;

    @SerializedName("delivery_text")
    public String deliveryText = "";

    @SerializedName("delivery_time")
    public String deliveryTime = "";

    @SerializedName("distance_info_type")
    public String distanceInfoType = "";

    @SerializedName("latitude")
    public float latitude;

    @SerializedName("longitude")
    public float longitude;

    @SerializedName("poi_city")
    public String poiCity;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("shop_info")
    public String shopInfo;

    @SerializedName("store_numbers")
    public int storeNumbers;

    @SerializedName("user_distance")
    public String userDistance;

    @SerializedName("user_locate_scene")
    public int userLocateScene;

    public final int getCityNumbers() {
        return this.cityNumbers;
    }

    public final String getDeliveryText() {
        return this.deliveryText;
    }

    public final String getDeliveryTime() {
        return this.deliveryTime;
    }

    public final String getDistanceInfoType() {
        return this.distanceInfoType;
    }

    public final float getLatitude() {
        return this.latitude;
    }

    public final float getLongitude() {
        return this.longitude;
    }

    public final String getPoiCity() {
        return this.poiCity;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getShopInfo() {
        return this.shopInfo;
    }

    public final int getStoreNumbers() {
        return this.storeNumbers;
    }

    public final String getUserDistance() {
        return this.userDistance;
    }

    public final int getUserLocateScene() {
        return this.userLocateScene;
    }

    public final String getPoiDistanceText() {
        if (!TextUtils.isEmpty(this.deliveryText)) {
            return this.deliveryText;
        }
        if (!TextUtils.isEmpty(this.userDistance)) {
            return this.userDistance;
        }
        if (!TextUtils.isEmpty(this.poiCity)) {
            return this.poiCity;
        }
        return "";
    }

    public final void setCityNumbers(int i) {
        this.cityNumbers = i;
    }

    public final void setLatitude(float f) {
        this.latitude = f;
    }

    public final void setLongitude(float f) {
        this.longitude = f;
    }

    public final void setPoiCity(String str) {
        this.poiCity = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setShopInfo(String str) {
        this.shopInfo = str;
    }

    public final void setStoreNumbers(int i) {
        this.storeNumbers = i;
    }

    public final void setUserDistance(String str) {
        this.userDistance = str;
    }

    public final void setUserLocateScene(int i) {
        this.userLocateScene = i;
    }

    public final void setDeliveryText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deliveryText = str;
    }

    public final void setDeliveryTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deliveryTime = str;
    }

    public final void setDistanceInfoType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distanceInfoType = str;
    }
}
