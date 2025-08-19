package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class ConversationCellInfoStruct implements Serializable {

    @SerializedName("share_user_follow_status")
    public int followStatus;

    @SerializedName("show_conversation_cell_btn")
    public boolean isCanShowChat;

    public int getFollowStatus() {
        return this.followStatus;
    }

    public boolean isCanShowChat() {
        return this.isCanShowChat;
    }
}
