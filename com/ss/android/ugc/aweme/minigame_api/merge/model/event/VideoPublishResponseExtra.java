package com.ss.android.ugc.aweme.minigame_api.merge.model.event;

import java.io.Serializable;

/* loaded from: classes30.dex */
public class VideoPublishResponseExtra implements Serializable {
    public String errorMsg;
    public String groupId;
    public boolean isFastShoot;
    public boolean isPrivateShare;
    public boolean success;

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public boolean isFastShoot() {
        return this.isFastShoot;
    }

    public boolean isPrivateShare() {
        return this.isPrivateShare;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setFastShoot(boolean z) {
        this.isFastShoot = z;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setPrivateShare(boolean z) {
        this.isPrivateShare = z;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }
}
