package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PopupBodyExtraInfo implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName("jump_link")
    public final String jumpLink;

    @SerializedName("jump_type")
    public final int jumpType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getDesc() {
        return this.desc;
    }

    public final String getJumpLink() {
        return this.jumpLink;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final String getTitle() {
        return this.title;
    }

    public PopupBodyExtraInfo() {
        this(null, null, 2, null);
    }

    public PopupBodyExtraInfo(String str, String str2, int i, String str3) {
        this.title = str;
        this.desc = str2;
        this.jumpType = i;
        this.jumpLink = str3;
    }
}
