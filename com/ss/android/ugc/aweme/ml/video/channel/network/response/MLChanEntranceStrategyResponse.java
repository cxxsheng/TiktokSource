package com.ss.android.ugc.aweme.ml.video.channel.network.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes45.dex */
public final class MLChanEntranceStrategyResponse extends BaseResponse {

    @SerializedName("strategy")
    public final Integer a;

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public MLChanEntranceStrategyResponse() {
        this(null);
    }

    public MLChanEntranceStrategyResponse(Integer num) {
        this.a = num;
    }
}
