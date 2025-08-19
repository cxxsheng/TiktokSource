package com.ss.android.ugc.aweme.im.group.impl.business.join.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupVerifyResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public GroupVerifyInfo groupVerifyInfo;

    public final GroupVerifyInfo getGroupVerifyInfo() {
        return this.groupVerifyInfo;
    }

    public final void setGroupVerifyInfo(GroupVerifyInfo groupVerifyInfo) {
        this.groupVerifyInfo = groupVerifyInfo;
    }
}
