package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.UserJoinGroupInfo;
import com.ss.ugc.aweme.UserMutualFollowInfo;
import java.util.List;

/* loaded from: classes13.dex */
public final class ImSocialAgragationResponseInfo extends BaseResponse {

    @SerializedName("mutual_follow_time_infos")
    public final List<UserMutualFollowInfo> a;

    @SerializedName("join_group_time_infos")
    public final List<UserJoinGroupInfo> b;

    public final List<UserJoinGroupInfo> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<UserMutualFollowInfo> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public ImSocialAgragationResponseInfo() {
        this(null, null);
    }

    public ImSocialAgragationResponseInfo(List<UserMutualFollowInfo> list, List<UserJoinGroupInfo> list2) {
        this.a = list;
        this.b = list2;
    }
}
