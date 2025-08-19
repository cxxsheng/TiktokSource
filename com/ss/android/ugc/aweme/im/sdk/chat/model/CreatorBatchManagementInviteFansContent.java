package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public final class CreatorBatchManagementInviteFansContent extends BaseContent {

    @SerializedName("group_count")
    public int groupCount;

    @SerializedName("group_member_count")
    public int groupMemberCount;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_avatar")
    public String userAvatar;

    @SerializedName("user_id")
    public long userId;

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final int getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final long getUserId() {
        return this.userId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e28);
    }

    public final void setGroupCount(int i) {
        this.groupCount = i;
    }

    public final void setGroupMemberCount(int i) {
        this.groupMemberCount = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserAvatar(String str) {
        this.userAvatar = str;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }
}
