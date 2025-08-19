package com.ss.android.ugc.aweme.follow.presenter;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public class FollowingsLatestAweme extends BaseResponse {

    @SerializedName("rec_num")
    public int a;

    @SerializedName("intimate_users")
    public List<Object> b;
}
