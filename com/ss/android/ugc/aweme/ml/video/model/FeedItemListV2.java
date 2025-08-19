package com.ss.android.ugc.aweme.ml.video.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.longvideo.WatchHistory;
import java.util.List;

/* loaded from: classes45.dex */
public final class FeedItemListV2 extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("latest_history")
    public WatchHistory b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("log_pb")
    public LogPbBean d;

    public final WatchHistory LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<Aweme> getItems() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }
}
