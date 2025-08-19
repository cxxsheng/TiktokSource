package com.ss.android.ugc.aweme.friends.friendlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes33.dex */
public final class FamiliarUserList extends BaseResponse {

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
        return this.j;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final int LJJLIIJ() {
        return this.d;
    }

    public final int LJJLJ() {
        return this.e;
    }

    public final String LJJLJLI() {
        return this.f;
    }

    public final List<String> LJJLL() {
        return this.k;
    }

    public final Long LJJZ() {
        return this.g;
    }

    public final Boolean LJJZZI() {
        return this.h;
    }

    public final int getCursor() {
        return this.b;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final List<User> getUserList() {
        return this.a;
    }
}
