package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class LiveLocalLifeCardBanner implements Serializable {

    @SerializedName("poi_city")
    public String poiCity;

    @SerializedName("poi_district")
    public String poiDistrict;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_rank_name")
    public String poiRankName;

    @SerializedName("poi_town")
    public String poiTown;

    @SerializedName("user_distance")
    public String userDistance;

    @SerializedName("user_locate_scene")
    public int userLocateScene;

    public final String getPoiCity() {
        return this.poiCity;
    }

    public final String getPoiDistrict() {
        return this.poiDistrict;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiRankName() {
        return this.poiRankName;
    }

    public final String getPoiTown() {
        return this.poiTown;
    }

    public final String getUserDistance() {
        return this.userDistance;
    }

    public final int getUserLocateScene() {
        return this.userLocateScene;
    }

    public final void setPoiCity(String str) {
        this.poiCity = str;
    }

    public final void setPoiDistrict(String str) {
        this.poiDistrict = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiRankName(String str) {
        this.poiRankName = str;
    }

    public final void setPoiTown(String str) {
        this.poiTown = str;
    }

    public final void setUserDistance(String str) {
        this.userDistance = str;
    }

    public final void setUserLocateScene(int i) {
        this.userLocateScene = i;
    }
}
