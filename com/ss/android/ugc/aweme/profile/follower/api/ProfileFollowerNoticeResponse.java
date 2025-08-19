package com.ss.android.ugc.aweme.profile.follower.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;

/* loaded from: classes13.dex */
public final class ProfileFollowerNoticeResponse extends BaseResponse {

    @SerializedName("new_follower_notice")
    public final ProfileNewFollowerNotice newFollowerNotice;

    @SerializedName("uid")
    public final String uid;

    public final ProfileNewFollowerNotice getNewFollowerNotice() {
        return this.newFollowerNotice;
    }

    public final String getUid() {
        return this.uid;
    }
}
