package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1144960fn9;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class LoginActionParams extends C1144960fn9 {

    @SerializedName("jump_login_source")
    public final String jumpLoginSource;

    public final String getJumpLoginSource() {
        return this.jumpLoginSource;
    }

    public LoginActionParams() {
        this(null);
    }

    public LoginActionParams(String str) {
        this.jumpLoginSource = str;
    }
}
