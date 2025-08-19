package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes53.dex */
public final class TopKFriendListResponse extends BaseResponse {

    @SerializedName("sec_friends")
    public final List<String> a;

    @SerializedName("sec_peoples")
    public final List<String> b;

    @SerializedName("biz_status_code")
    public final Integer c;

    public final Integer LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<String> LJJLIIJ() {
        return this.b;
    }
}
