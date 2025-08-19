package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class GetIMCardDataBody {

    @SerializedName("data_type")
    public String dataType;

    @SerializedName("ext")
    public String extra;

    public final String getDataType() {
        return this.dataType;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final void setDataType(String str) {
        this.dataType = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }
}
