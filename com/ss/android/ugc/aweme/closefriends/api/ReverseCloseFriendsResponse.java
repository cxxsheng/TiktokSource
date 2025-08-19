package com.ss.android.ugc.aweme.closefriends.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes33.dex */
public final class ReverseCloseFriendsResponse extends BaseResponse {

    @SerializedName("reverse_user_list")
    public List<? extends User> a;

    @SerializedName("total")
    public int b;

    @SerializedName("uid_list")
    public List<String> c;

    public final List<String> LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<User> getItems() {
        return this.a;
    }
}
