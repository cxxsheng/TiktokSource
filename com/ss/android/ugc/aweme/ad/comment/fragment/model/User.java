package com.ss.android.ugc.aweme.ad.comment.fragment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class User implements Serializable {

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("nickname")
    public String nickName;

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }
}
