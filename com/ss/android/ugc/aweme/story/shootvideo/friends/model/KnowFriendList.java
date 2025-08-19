package com.ss.android.ugc.aweme.story.shootvideo.friends.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class KnowFriendList extends BaseResponse {

    @SerializedName("friend_list")
    public List<User> a;

    @SerializedName("rid")
    public String b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("has_more")
    public boolean d;

    @SerializedName("new_user_count")
    public int e;

    @SerializedName("log_pb")
    public LogPbBean f;

    @SerializedName("shield_im_user")
    public List<String> g;

    @SerializedName("vcd_count")
    public int h;

    @SerializedName("hotsoon_has_more")
    public int i;

    @SerializedName("hotsoon_text")
    public String j;

    public final int LJJLIIIJLJLI() {
        return this.h;
    }

    public final int getCursor() {
        return this.c;
    }

    public final boolean hasMore() {
        return this.d;
    }

    public final List<User> getUserList() {
        if (this.a == null) {
            this.a = new ArrayList(0);
        }
        return this.a;
    }
}
