package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class WechatCALink implements Serializable {

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("name")
    public String name;

    @SerializedName("wechat_ca_id")
    public String wechatId;

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getWechatId() {
        return this.wechatId;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setWechatId(String str) {
        this.wechatId = str;
    }
}
