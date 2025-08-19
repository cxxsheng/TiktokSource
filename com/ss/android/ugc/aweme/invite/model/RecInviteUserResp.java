package com.ss.android.ugc.aweme.invite.model;

import X.C2251091Cwy;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes44.dex */
public final class RecInviteUserResp extends BaseResponse {

    @SerializedName("user_list")
    public List<C2251091Cwy> a;

    @SerializedName("cursor")
    public Integer b;

    @SerializedName("has_more")
    public Boolean c;

    public final Integer getCursor() {
        return this.b;
    }

    public final Boolean getHasMore() {
        return this.c;
    }

    public final List<C2251091Cwy> getUserList() {
        return this.a;
    }

    public final void setUserList(List<C2251091Cwy> list) {
        this.a = list;
    }
}
