package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class ActiveResponse extends BaseResponse {

    @SerializedName("data")
    public final List<UserActiveInfo> a;

    @SerializedName("conv_data")
    public final List<GroupActiveInfo> b;

    @SerializedName("not_friend_data")
    public final List<UserActiveInfo> c;

    public final List<UserActiveInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<GroupActiveInfo> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final List<UserActiveInfo> LJJLIIJ() {
        return this.c;
    }
}
