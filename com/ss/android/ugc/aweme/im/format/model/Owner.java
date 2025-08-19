package com.ss.android.ugc.aweme.im.format.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class Owner implements Serializable {

    @SerializedName("avatar_url")
    public final String avatarUrl;

    @SerializedName("nick_name")
    public final String nickName;

    @SerializedName("sex")
    public final Long sex;

    @SerializedName("user_id")
    public final long userId;

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Long getSex() {
        return this.sex;
    }

    public final long getUserId() {
        return this.userId;
    }
}
