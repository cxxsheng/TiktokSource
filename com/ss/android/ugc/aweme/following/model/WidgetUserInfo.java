package com.ss.android.ugc.aweme.following.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class WidgetUserInfo implements Serializable {

    @SerializedName("avatar")
    public final UrlModel avatarThumb;

    @SerializedName("nickname")
    public final String nickname;

    @SerializedName("user_id")
    public final String uid;

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUid() {
        return this.uid;
    }
}
