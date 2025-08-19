package com.ss.android.ugc.aweme.im.group.api.exp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class CreateGroupPanelDataConfigModel implements Serializable {

    @SerializedName("im_friend_tag_show")
    public Integer friendTagShow = 0;

    @SerializedName("im_create_group_panel_recent_conv_top")
    public Integer createGroupPanelRecentConvTop = 0;

    public final Integer getCreateGroupPanelRecentConvTop() {
        return this.createGroupPanelRecentConvTop;
    }

    public final Integer getFriendTagShow() {
        return this.friendTagShow;
    }

    public final void setCreateGroupPanelRecentConvTop(Integer num) {
        this.createGroupPanelRecentConvTop = num;
    }

    public final void setFriendTagShow(Integer num) {
        this.friendTagShow = num;
    }
}
