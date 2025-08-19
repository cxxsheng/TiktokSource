package com.ss.android.ugc.aweme.poi.ugc.model;

import X.C368240EPb;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
public final class PoiSimplifyInfo extends UgcPopupSimplifyInfo {

    @SerializedName("distance")
    public String distance = "";

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_score_info")
    public final C368240EPb poiScoreInfo;

    @SerializedName("score_distance")
    public final String scoreDistance;

    public final String getDistance() {
        return this.distance;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getId() {
        return this.poiId;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getName() {
        return this.poiName;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final C368240EPb getPoiScoreInfo() {
        return this.poiScoreInfo;
    }

    public final String getScoreDistance() {
        return this.scoreDistance;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getScoreDistanceText() {
        return this.scoreDistance;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public C368240EPb getScoreInfo() {
        return this.poiScoreInfo;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getPoiScore() {
        C368240EPb c368240EPb = this.poiScoreInfo;
        if (c368240EPb != null) {
            return c368240EPb.LIZ();
        }
        return null;
    }

    public final void setDistance(String str) {
        this.distance = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }
}
