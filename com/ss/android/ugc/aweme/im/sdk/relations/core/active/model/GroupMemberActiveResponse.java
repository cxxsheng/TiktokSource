package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class GroupMemberActiveResponse extends BaseResponse {

    @SerializedName("friends")
    public final List<GroupMemberActiveInfo> a;

    public final List<GroupMemberActiveInfo> LJJLIIIJLJLI() {
        return this.a;
    }
}
