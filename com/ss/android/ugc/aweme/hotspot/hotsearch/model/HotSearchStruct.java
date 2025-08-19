package com.ss.android.ugc.aweme.hotspot.hotsearch.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public final class HotSearchStruct extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("log_pb")
    public final LogPbBean b;

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.b;
    }
}
