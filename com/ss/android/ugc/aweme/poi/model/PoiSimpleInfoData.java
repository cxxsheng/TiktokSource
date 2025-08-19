package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class PoiSimpleInfoData implements Serializable {

    @SerializedName("biz_code")
    public String bizCode = "";

    public final String getBizCode() {
        return this.bizCode;
    }

    public final void setBizCode(String str) {
        this.bizCode = str;
    }
}
