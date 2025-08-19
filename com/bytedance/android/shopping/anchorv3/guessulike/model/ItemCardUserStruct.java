package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class ItemCardUserStruct implements Serializable {

    @SerializedName("avatar")
    public final ECUrlModel avatar;

    @SerializedName("id")
    public final String id;

    @SerializedName("is_followed")
    public final Boolean isFollowed;

    @SerializedName("nickname")
    public final String nickname;

    public final ECUrlModel getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final Boolean isFollowed() {
        return this.isFollowed;
    }
}
