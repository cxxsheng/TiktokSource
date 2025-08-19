package com.ss.android.ugc.aweme.discover.hotspot.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.share.command.UrlStruct;

/* loaded from: classes54.dex */
public final class UserInfoStruct extends BaseResponse {

    @SerializedName("avatar_thumb")
    public UrlStruct d;

    @SerializedName("uid")
    public String a = "";

    @SerializedName("short_id")
    public String b = "";

    @SerializedName("nickname")
    public String c = "";

    @SerializedName("follower_count")
    public Integer e = 0;

    @SerializedName("custom_verify")
    public String f = "";

    @SerializedName("follow_status")
    public Integer g = 0;
}
