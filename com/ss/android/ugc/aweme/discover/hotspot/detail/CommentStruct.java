package com.ss.android.ugc.aweme.discover.hotspot.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes45.dex */
public final class CommentStruct extends BaseResponse {

    @SerializedName("user_info")
    public UserInfoStruct d;

    @SerializedName("user_digg")
    public Boolean f;

    @SerializedName("cid")
    public String a = "";

    @SerializedName("aweme_id")
    public String b = "";

    @SerializedName("digg_count")
    public Integer c = 0;

    @SerializedName("text")
    public String e = "";
}
