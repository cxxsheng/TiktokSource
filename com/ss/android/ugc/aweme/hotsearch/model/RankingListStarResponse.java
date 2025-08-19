package com.ss.android.ugc.aweme.hotsearch.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingListStarResponse extends BaseResponse {

    @SerializedName("user_list")
    public List<Object> a;

    @SerializedName("active_time")
    public String b;

    @SerializedName("banner_url")
    public UrlModel c;

    @SerializedName("share_info")
    public ShareInfo d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("weekly_bill_info")
    public BillboardWeeklyInfo f;
}
