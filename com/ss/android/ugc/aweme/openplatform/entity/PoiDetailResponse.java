package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes11.dex */
public final class PoiDetailResponse {

    @SerializedName("poi_info")
    public PoiInfo poiInfo;

    public final PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final void setPoiInfo(PoiInfo poiInfo) {
        this.poiInfo = poiInfo;
    }
}
