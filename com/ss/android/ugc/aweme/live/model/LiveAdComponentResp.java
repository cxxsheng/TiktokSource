package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.jsonadapter.JsonToStringAdapter;

/* loaded from: classes53.dex */
public class LiveAdComponentResp extends BaseResponse {

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String a;
}
