package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class LynxCommonCard implements Serializable {

    @SerializedName("lynx_config")
    public final LynxConfig lynxConfig;

    @SerializedName("lynx_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String lynxData;

    @SerializedName("lynx_track")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String lynxTrack;

    public final LynxConfig getLynxConfig() {
        return this.lynxConfig;
    }

    public final String getLynxData() {
        return this.lynxData;
    }

    public final String getLynxTrack() {
        return this.lynxTrack;
    }
}
