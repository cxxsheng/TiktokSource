package com.ss.android.ugc.aweme.poi.ugc.model;

import X.C368240EPb;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
public final class BrandSimplifyInfo extends UgcPopupSimplifyInfo {

    @SerializedName("brand_id")
    public String brandId;

    @SerializedName("brand_name")
    public String brandName;

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getPoiScore() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getScoreDistanceText() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public C368240EPb getScoreInfo() {
        return null;
    }

    public final String getBrandId() {
        return this.brandId;
    }

    public final String getBrandName() {
        return this.brandName;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getId() {
        return this.brandId;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo
    public String getName() {
        return this.brandName;
    }

    public final void setBrandId(String str) {
        this.brandId = str;
    }

    public final void setBrandName(String str) {
        this.brandName = str;
    }
}
