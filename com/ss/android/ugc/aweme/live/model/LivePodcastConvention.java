package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes13.dex */
public class LivePodcastConvention extends BaseResponse {

    @SerializedName("convention_type")
    public int a;

    @SerializedName("has_broken_the_rule")
    public boolean b;

    @SerializedName("broken_rule_index")
    public int c;

    @SerializedName("rule_content")
    public String d;

    @SerializedName("target_url")
    public String e;
}
