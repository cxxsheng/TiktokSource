package com.ss.android.ugc.aweme.im.sdk.detail.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupPasswordDetail implements Serializable {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("share_channel")
    public int shareChannel;

    @SerializedName("token")
    public String token;

    public final String getDescription() {
        return this.description;
    }

    public final int getShareChannel() {
        return this.shareChannel;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setShareChannel(int i) {
        this.shareChannel = i;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
