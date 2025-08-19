package com.ss.android.ugc.aweme.profile.guide.flow;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class ProfileGuideFlowParam implements Serializable {

    @SerializedName("nick_name_hint")
    public String nickNameHint;

    public final String getNickNameHint() {
        return this.nickNameHint;
    }

    public final void setNickNameHint(String str) {
        this.nickNameHint = str;
    }
}
