package com.ss.android.ugc.aweme.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes36.dex */
public final class ProfileVideoModel extends BaseResponse {

    @SerializedName("aweme_model")
    public Aweme a;

    public final Aweme getAweme() {
        return this.a;
    }
}
