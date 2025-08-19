package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class SearchHorizontalLoadMoreResultV2 {

    @SerializedName("remaining_data")
    public SearchHorizontalV2RemainingData remainingData;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("status_code")
    public Integer statusCode = -1;

    @SerializedName("msg")
    public String msg = "";

    public final SearchHorizontalV2RemainingData LIZ() {
        return this.remainingData;
    }

    public final Integer LIZIZ() {
        return this.statusCode;
    }

    public final void LIZJ(SearchHorizontalV2RemainingData searchHorizontalV2RemainingData) {
        this.remainingData = searchHorizontalV2RemainingData;
    }

    public final void LIZLLL(String str) {
        this.scene = str;
    }

    public final void LJ(Integer num) {
        this.statusCode = num;
    }
}
