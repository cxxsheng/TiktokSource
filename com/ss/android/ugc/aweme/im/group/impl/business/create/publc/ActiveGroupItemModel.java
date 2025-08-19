package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class ActiveGroupItemModel implements Serializable {

    @SerializedName("creator_uid")
    public String creatorUid;

    @SerializedName("group_member_count")
    public Integer groupCount = 0;

    @SerializedName("group_create_type")
    public Integer groupCreateType = 0;

    @SerializedName("group_icon")
    public String groupIcon;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("group_name")
    public String groupName;

    @SerializedName("owner_uid")
    public String ownerUid;

    @SerializedName("sub_title")
    public String subTitle;

    public final String getCreatorUid() {
        return this.creatorUid;
    }

    public final Integer getGroupCount() {
        return this.groupCount;
    }

    public final Integer getGroupCreateType() {
        return this.groupCreateType;
    }

    public final String getGroupIcon() {
        return this.groupIcon;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getOwnerUid() {
        return this.ownerUid;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final void setCreatorUid(String str) {
        this.creatorUid = str;
    }

    public final void setGroupCount(Integer num) {
        this.groupCount = num;
    }

    public final void setGroupCreateType(Integer num) {
        this.groupCreateType = num;
    }

    public final void setGroupIcon(String str) {
        this.groupIcon = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final void setOwnerUid(String str) {
        this.ownerUid = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }
}
