package com.ss.android.ugc.aweme.live_ad.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.jsonadapter.JsonToStringAdapter;

/* loaded from: classes20.dex */
public final class LiveAdComponentResp extends BaseResponse {

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String a;

    public final String LJJLIIIJLJLI() {
        return this.a;
    }
}
