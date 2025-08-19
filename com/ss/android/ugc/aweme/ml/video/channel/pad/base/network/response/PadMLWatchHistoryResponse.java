package com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes45.dex */
public final class PadMLWatchHistoryResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public final List<Aweme> a;

    @SerializedName("has_more")
    public final boolean b;

    @SerializedName("offset")
    public final long c;

    @SerializedName("log_pb")
    public final LogPbBean d;

    public final List<Aweme> LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }

    public final long getOffset() {
        return this.c;
    }

    public PadMLWatchHistoryResponse() {
        this(new ArrayList(), false, 0L, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PadMLWatchHistoryResponse(List<? extends Aweme> list, boolean z, long j, LogPbBean logPbBean) {
        this.a = list;
        this.b = z;
        this.c = j;
        this.d = logPbBean;
    }
}
