package com.ss.android.ugc.aweme.discovery.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes.dex */
public final class DiscoveryUserResponse extends BaseResponse {

    @SerializedName("data")
    public List<FamiliarFeed> a;

    @SerializedName("has_more")
    public int b;

    @SerializedName("cursor")
    public long c;

    @SerializedName("level")
    public int d;

    @SerializedName("log_pb")
    public LogPbBean e;
}
