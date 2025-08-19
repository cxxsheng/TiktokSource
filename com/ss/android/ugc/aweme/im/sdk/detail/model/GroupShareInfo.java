package com.ss.android.ugc.aweme.im.sdk.detail.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupShareInfo extends BaseResponse implements Serializable {

    @SerializedName("data")
    public GroupPasswordInfo groupPasswordInfo;

    public final GroupPasswordInfo getGroupPasswordInfo() {
        return this.groupPasswordInfo;
    }

    public final void setGroupPasswordInfo(GroupPasswordInfo groupPasswordInfo) {
        this.groupPasswordInfo = groupPasswordInfo;
    }
}
