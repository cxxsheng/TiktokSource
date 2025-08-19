package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes44.dex */
public final class ProfileCardInfoResponse extends BaseResponse {

    @SerializedName("user")
    public User a;

    @SerializedName("user_posts")
    public List<Aweme> b;

    @SerializedName("consecutive_chat_days")
    public int c;

    @SerializedName("is_visit_profile")
    public Boolean d;

    @SerializedName("is_user_post")
    public Boolean e;

    @SerializedName("is_valid")
    public Boolean f;

    @SerializedName("card_description")
    public String g = "";

    public final int LJJLIIIJLJLI() {
        return this.c;
    }

    public final Boolean LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final Boolean LJJLIIJ() {
        return this.d;
    }

    public final List<Aweme> getAwemeList() {
        return this.b;
    }

    public final User getUser() {
        return this.a;
    }
}
