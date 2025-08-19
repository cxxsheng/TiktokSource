package com.ss.android.ugc.aweme.sticker.data;

import X.C408990Fu2;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class SubscribeItem {

    @SerializedName("Avatar")
    public C408990Fu2 avatar;

    @SerializedName("id")
    public String idStr;

    public final C408990Fu2 getAvatar() {
        return this.avatar;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final void setAvatar(C408990Fu2 c408990Fu2) {
        this.avatar = c408990Fu2;
    }

    public final void setIdStr(String str) {
        this.idStr = str;
    }
}
