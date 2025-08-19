package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class FollowingResponse extends BaseResponse {

    @SerializedName("max_time")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("total")
    public int d;

    @SerializedName("min_time")
    public long e;

    @SerializedName("offset")
    public int f;

    @SerializedName("vcd_count")
    public int h;

    @SerializedName("hotsoon_text")
    public String i;

    @SerializedName("hotsoon_has_more")
    public int j;

    @SerializedName("followings")
    public List<? extends User> a = new ArrayList();

    @SerializedName("rec_has_more")
    public boolean g = true;

    public final boolean getHasMore() {
        return this.c;
    }

    public final List<User> getItems() {
        return this.a;
    }

    public final int getOffset() {
        return this.f;
    }
}
