package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class PoiSimpleInfo implements Serializable {

    @SerializedName("data")
    public PoiSimpleInfoData data = new PoiSimpleInfoData();

    @SerializedName("success")
    public Boolean success = Boolean.FALSE;

    public final PoiSimpleInfoData getData() {
        return this.data;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final void setData(PoiSimpleInfoData poiSimpleInfoData) {
        this.data = poiSimpleInfoData;
    }

    public final void setSuccess(Boolean bool) {
        this.success = bool;
    }
}
