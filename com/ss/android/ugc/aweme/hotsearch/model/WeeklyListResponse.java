package com.ss.android.ugc.aweme.hotsearch.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public class WeeklyListResponse extends BaseResponse {

    @SerializedName("billboard_weekly_list")
    public List<BillboardWeeklyInfo> a;
}
