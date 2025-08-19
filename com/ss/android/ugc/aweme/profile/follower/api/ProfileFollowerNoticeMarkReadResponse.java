package com.ss.android.ugc.aweme.profile.follower.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;

/* loaded from: classes13.dex */
public final class ProfileFollowerNoticeMarkReadResponse extends BaseResponse {

    @SerializedName("uid")
    public final String a;

    @SerializedName("new_follower_notice")
    public final ProfileNewFollowerNotice b;

    public final ProfileNewFollowerNotice getNewFollowerNotice() {
        return this.b;
    }

    public final String getUid() {
        return this.a;
    }
}
