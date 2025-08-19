package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class ShareExtraInfo implements Serializable {

    @SerializedName("can_show_share_user")
    public String canShowShareUser = "0";

    @SerializedName("share_user_name_with_remark")
    public String shareUserNameWithRemark = "";

    @SerializedName("object_id")
    public String objectId = "";

    public final String getCanShowShareUser() {
        return this.canShowShareUser;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public final String getShareUserNameWithRemark() {
        return this.shareUserNameWithRemark;
    }

    public final void setCanShowShareUser(String str) {
        this.canShowShareUser = str;
    }

    public final void setObjectId(String str) {
        this.objectId = str;
    }

    public final void setShareUserNameWithRemark(String str) {
        this.shareUserNameWithRemark = str;
    }
}
