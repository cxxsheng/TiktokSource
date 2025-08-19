package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class SearchLoadMoreRemainingResult {

    @SerializedName("remaining_data")
    public SearchLoadMoreRemainingData remainingData;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("status_code")
    public Integer statusCode = -1;

    @SerializedName("msg")
    public String msg = "";

    public final SearchLoadMoreRemainingData LIZ() {
        return this.remainingData;
    }

    public final Integer LIZIZ() {
        return this.statusCode;
    }
}
