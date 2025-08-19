package com.ss.android.ugc.aweme.profile.fansshake;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes33.dex */
public class CommitUrgeResponse extends BaseResponse {

    @SerializedName("can_send_gift")
    public boolean can_send_gift;

    @SerializedName("ctl_map")
    public String fansShakeData;
}
