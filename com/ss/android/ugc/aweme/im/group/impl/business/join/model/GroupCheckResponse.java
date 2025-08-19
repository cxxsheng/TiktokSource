package com.ss.android.ugc.aweme.im.group.impl.business.join.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupCheckResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public GroupCheckInfo groupCheckInfo;

    public final GroupCheckInfo getGroupCheckInfo() {
        return this.groupCheckInfo;
    }

    public final void setGroupCheckInfo(GroupCheckInfo groupCheckInfo) {
        this.groupCheckInfo = groupCheckInfo;
    }
}
