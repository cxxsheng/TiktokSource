package com.ss.android.ugc.aweme.following;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes.dex */
public final class AnnouncementUserResponse extends BaseResponse {

    @SerializedName("user_list")
    public final List<User> a;
}
