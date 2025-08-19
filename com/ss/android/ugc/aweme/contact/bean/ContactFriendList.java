package com.ss.android.ugc.aweme.contact.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes33.dex */
public class ContactFriendList<T extends User> extends BaseResponse {

    @SerializedName("cursor")
    public int a;

    @SerializedName("type")
    public int b;

    @SerializedName(alternate = {"user_list"}, value = "social_users")
    public List<T> c;

    @SerializedName("has_more")
    public boolean d;

    @SerializedName("total_count")
    public int e;

    @SerializedName("register_count")
    public int f;

    @SerializedName("log_pb")
    public LogPbBean g;

    public final int LJJLIIIJLJLI() {
        return this.f;
    }

    public final int getCursor() {
        return this.a;
    }

    public final List<T> getFriends() {
        return this.c;
    }

    public final LogPbBean getLogPbBean() {
        return this.g;
    }

    public final int getType() {
        return this.b;
    }

    public final boolean isHasMore() {
        return this.d;
    }

    public final void setCursor(int i) {
        this.a = i;
    }

    public final void setHasMore(boolean z) {
        this.d = z;
    }

    public final void setType(int i) {
        this.b = i;
    }
}
