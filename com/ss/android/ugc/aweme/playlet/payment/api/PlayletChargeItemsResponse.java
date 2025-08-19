package com.ss.android.ugc.aweme.playlet.payment.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class PlayletChargeItemsResponse extends BaseResponse implements Serializable {

    @SerializedName("aweme_list")
    public final List<Aweme> awemes;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    public final List<Aweme> getAwemes() {
        return this.awemes;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }
}
