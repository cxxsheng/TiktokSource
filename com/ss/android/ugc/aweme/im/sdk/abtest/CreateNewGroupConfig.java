package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes31.dex */
public final class CreateNewGroupConfig {

    @SerializedName("avatars")
    public List<String> avatars;

    public final List<String> getAvatars() {
        return this.avatars;
    }

    public final void setAvatars(List<String> list) {
        this.avatars = list;
    }
}
