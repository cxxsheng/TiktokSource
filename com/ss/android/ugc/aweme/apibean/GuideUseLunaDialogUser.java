package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes42.dex */
public final class GuideUseLunaDialogUser {

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("id")
    public String id;

    @SerializedName("nick_name")
    public String nickName;

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }
}
