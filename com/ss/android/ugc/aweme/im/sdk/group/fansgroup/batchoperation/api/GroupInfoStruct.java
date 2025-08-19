package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class GroupInfoStruct implements Serializable {

    @SerializedName("avatar")
    public String avatar;

    @SerializedName("group_id")
    public Long groupId;

    @SerializedName("group_name")
    public String groupName;

    public final String getAvatar() {
        return this.avatar;
    }

    public final Long getGroupId() {
        return this.groupId;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setGroupId(Long l) {
        this.groupId = l;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }
}
