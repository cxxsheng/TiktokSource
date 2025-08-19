package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes2.dex */
public final class ImFamiliarUserList extends BaseResponse {

    @SerializedName("user_list")
    public List<? extends User> a;

    @SerializedName("cursor")
    public int b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("hotsoon_filtered_count")
    public int d;

    @SerializedName("hotsoon_has_more")
    public int e;

    @SerializedName("hotsoon_text")
    public String f;

    @SerializedName("total")
    public Long g;

    @SerializedName("total_accurate")
    public Boolean h;

    @SerializedName("friend_list")
    public List<String> i;

    @SerializedName("close_friend_list")
    public List<String> j;

    @SerializedName("pitaya_skii_user_list")
    public List<String> k;

    public final List<String> LJJLIIIJLJLI() {
        return this.i;
    }
}
