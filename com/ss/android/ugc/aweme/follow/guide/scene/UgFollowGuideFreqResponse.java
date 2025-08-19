package com.ss.android.ugc.aweme.follow.guide.scene;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public final class UgFollowGuideFreqResponse extends BaseResponse {

    @SerializedName("not_pass_reason")
    public final String notPassReason = "";

    @SerializedName("pass_check")
    public final boolean passCheck;

    public final String getNotPassReason() {
        return this.notPassReason;
    }

    public final boolean getPassCheck() {
        return this.passCheck;
    }
}
