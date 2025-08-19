package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.NearbyVideoAttribute;

/* loaded from: classes17.dex */
public final class GuessLikeAuthorInfo {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("nickname")
    public NearbyVideoAttribute.GrouponTextStruct nickname;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final NearbyVideoAttribute.GrouponTextStruct getNickname() {
        return this.nickname;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setNickname(NearbyVideoAttribute.GrouponTextStruct grouponTextStruct) {
        this.nickname = grouponTextStruct;
    }
}
