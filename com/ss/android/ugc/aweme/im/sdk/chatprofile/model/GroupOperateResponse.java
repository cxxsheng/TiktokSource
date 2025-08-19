package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class GroupOperateResponse extends BaseResponse {

    @SerializedName("operation_info_list")
    public List<OperateInfo> a;

    @SerializedName("has_more")
    public Boolean b;

    @SerializedName("next_cursor")
    public Long c;

    public final List<OperateInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final Boolean getHasMore() {
        return this.b;
    }

    public final Long getNextCursor() {
        return this.c;
    }
}
