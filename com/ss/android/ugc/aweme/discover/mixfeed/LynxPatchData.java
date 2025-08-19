package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class LynxPatchData {

    @SerializedName("data")
    public JsonElement data;

    @SerializedName("data_id")
    public String dataId;

    public final JsonElement getData() {
        return this.data;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final void setData(JsonElement jsonElement) {
        this.data = jsonElement;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }
}
