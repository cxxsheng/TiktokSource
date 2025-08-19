package com.ss.android.ugc.aweme.im.streak.pet.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes12.dex */
public final class ConsistencyCheckResponse extends BaseResponse {

    @SerializedName("next_req_time")
    public final Long a;

    public final Long LJJLIIIJLJLI() {
        return this.a;
    }

    public ConsistencyCheckResponse() {
        this(null);
    }

    public ConsistencyCheckResponse(Long l) {
        this.a = l;
    }
}
