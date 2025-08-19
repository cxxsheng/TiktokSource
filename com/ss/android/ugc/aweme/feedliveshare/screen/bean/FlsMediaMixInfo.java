package com.ss.android.ugc.aweme.feedliveshare.screen.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class FlsMediaMixInfo extends BaseResponse {

    @SerializedName("cursor")
    public long a;

    @SerializedName("has_more")
    public int b;

    @SerializedName("aweme_list")
    public List<Aweme> c;

    @SerializedName("min_cursor")
    public long d;

    @SerializedName("log_pb")
    public LogPbBean e;
}
