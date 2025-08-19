package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes52.dex */
public final class InputSuggestSugResponse {

    @SerializedName("hit_keywords")
    public final List<String> hitWords;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("recommend_inputs")
    public final List<InputSuggestSugData> sugList;

    public final List<String> getHitWords() {
        return this.hitWords;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<InputSuggestSugData> getSugList() {
        return this.sugList;
    }
}
