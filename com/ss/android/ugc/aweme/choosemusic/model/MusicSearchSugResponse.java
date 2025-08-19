package com.ss.android.ugc.aweme.choosemusic.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public final class MusicSearchSugResponse extends BaseResponse {

    @SerializedName("sug_list")
    public List<SearchSugEntity> a;

    @SerializedName("rid")
    public String b = "";

    @SerializedName("log_pb")
    public LogPbBean c;

    @SerializedName("words_query_record")
    public final RecommendWordMob d;

    public final List<SearchSugEntity> LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.c;
    }

    public final String getRequestId() {
        return this.b;
    }
}
