package com.ss.android.ugc.aweme.im.group.api.exp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class ShowInvitePanelAfterCreatePublicGroupConfig implements Serializable {

    @SerializedName("show_invite_panel")
    public Integer showInvitePanel = 0;

    @SerializedName("add_follow_both_member")
    public Integer addFollowBothMember = 0;

    public final Integer getAddFollowBothMember() {
        return this.addFollowBothMember;
    }

    public final Integer getShowInvitePanel() {
        return this.showInvitePanel;
    }

    public final void setAddFollowBothMember(Integer num) {
        this.addFollowBothMember = num;
    }

    public final void setShowInvitePanel(Integer num) {
        this.showInvitePanel = num;
    }
}
