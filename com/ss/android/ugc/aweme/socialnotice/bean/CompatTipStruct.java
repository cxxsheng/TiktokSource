package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class CompatTipStruct implements Serializable {

    @SerializedName("show_compat_tip")
    public boolean showCompatTip;

    @SerializedName("toast_text")
    public String toastText = "";

    @SerializedName("avatar_text")
    public String avatarText = "";

    public final String getAvatarText() {
        return this.avatarText;
    }

    public final boolean getShowCompatTip() {
        return this.showCompatTip;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final void setAvatarText(String str) {
        this.avatarText = str;
    }

    public final void setShowCompatTip(boolean z) {
        this.showCompatTip = z;
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }
}
