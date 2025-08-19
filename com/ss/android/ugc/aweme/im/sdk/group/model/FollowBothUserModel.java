package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class FollowBothUserModel extends BaseResponse {

    @SerializedName("friend_uid_list")
    public ArrayList<FollowBothUserItem> a;

    @SerializedName("time_interval")
    public Long b;

    public final ArrayList<FollowBothUserItem> LJJLIIIJLJLI() {
        return this.a;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
