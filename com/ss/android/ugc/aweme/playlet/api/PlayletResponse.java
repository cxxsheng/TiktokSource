package com.ss.android.ugc.aweme.playlet.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class PlayletResponse extends BaseResponse implements Serializable {

    @SerializedName("ad_aweme")
    public Aweme adAweme;

    public final Aweme getAdAweme() {
        return this.adAweme;
    }

    public final void setAdAweme(Aweme aweme) {
        this.adAweme = aweme;
    }
}
