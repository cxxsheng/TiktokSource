package com.ss.android.ugc.aweme.feed.dislike;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes18.dex */
public final class RecommendStatusResponse extends BaseResponse {

    @SerializedName("recommend_status")
    public Long status = 0L;

    public final Long getStatus() {
        return this.status;
    }

    public final void setStatus(Long l) {
        this.status = l;
    }
}
