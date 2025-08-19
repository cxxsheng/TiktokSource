package com.ss.android.ugc.aweme.emoji.shop;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class Author implements Serializable {

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("name")
    public String name;

    @SerializedName("not_from_aweme")
    public boolean notFromAweme;

    @SerializedName("sec_uid")
    public String secUid;

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNotFromAweme() {
        return this.notFromAweme;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNotFromAweme(boolean z) {
        this.notFromAweme = z;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }
}
