package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1144960fn9;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class JumpActionParams extends C1144960fn9 {

    @SerializedName("close_popup")
    public final Boolean closePopup;

    @SerializedName("jump_link")
    public final String jumpLink;

    public final Boolean getClosePopup() {
        return this.closePopup;
    }

    public final String getJumpLink() {
        return this.jumpLink;
    }

    public JumpActionParams() {
        this(null, Boolean.TRUE);
    }

    public JumpActionParams(String str, Boolean bool) {
        this.jumpLink = str;
        this.closePopup = bool;
    }
}
