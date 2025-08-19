package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1143320fkV;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class ButtonInfo implements Serializable {
    public static final C1143320fkV Companion = new Object() { // from class: X.0fkV
    };

    @SerializedName("image_url")
    public final String imageUrl;

    @SerializedName("jump_link")
    public final String jumpLink;

    @SerializedName("jump_login")
    public final boolean jumpLogin;

    @SerializedName("jump_login_source")
    public final String jumpLoginSource;

    @SerializedName("jump_type")
    public final int jumpType;

    @SerializedName("method")
    public final int methodType;

    @SerializedName("text")
    public final String text;

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getJumpLink() {
        return this.jumpLink;
    }

    public final boolean getJumpLogin() {
        return this.jumpLogin;
    }

    public final String getJumpLoginSource() {
        return this.jumpLoginSource;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final int getMethodType() {
        return this.methodType;
    }

    public final String getText() {
        return this.text;
    }

    public ButtonInfo() {
        this(2, "", "", 0, false, null, null);
    }

    public ButtonInfo(int i, String str, String str2, int i2, boolean z, String str3, String str4) {
        this.jumpType = i;
        this.text = str;
        this.jumpLink = str2;
        this.methodType = i2;
        this.jumpLogin = z;
        this.jumpLoginSource = str3;
        this.imageUrl = str4;
    }
}
