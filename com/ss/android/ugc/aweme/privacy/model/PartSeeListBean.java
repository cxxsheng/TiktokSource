package com.ss.android.ugc.aweme.privacy.model;

import X.C20454914u8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes22.dex */
public final class PartSeeListBean extends BaseResponse {

    @SerializedName("part_see_user_list")
    public List<User> a;

    @SerializedName("count")
    public int b = -1;

    @SerializedName("part_see_conversation_list")
    public List<C20454914u8> c;

    public final List<C20454914u8> LJJLIIIJLJLI() {
        return this.c;
    }

    public final int getUserCount() {
        return this.b;
    }

    public final List<User> getUserList() {
        return this.a;
    }

    public final void setUserList(List<User> list) {
        this.a = list;
    }
}
