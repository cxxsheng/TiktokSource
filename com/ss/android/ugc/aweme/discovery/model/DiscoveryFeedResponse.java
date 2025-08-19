package com.ss.android.ugc.aweme.discovery.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes.dex */
public final class DiscoveryFeedResponse extends BaseResponse {

    @SerializedName("friend_watch_extra")
    public String a = "";

    @SerializedName("data")
    public List<Object> b;

    @SerializedName("log_pb")
    public LogPbBean c;
}
