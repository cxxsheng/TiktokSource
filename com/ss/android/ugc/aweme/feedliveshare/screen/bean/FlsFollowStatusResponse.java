package com.ss.android.ugc.aweme.feedliveshare.screen.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes17.dex */
public final class FlsFollowStatusResponse extends BaseResponse {

    @SerializedName("follow_status")
    public int a;

    public final int getFollowStatus() {
        return this.a;
    }
}
