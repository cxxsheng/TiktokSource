package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes38.dex */
public final class UserPunishInfo {

    @SerializedName("allow_self_unpunish")
    public final int allowSelfUnpunish;

    @SerializedName("web_view")
    public final int showWebView;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title = "";

    @SerializedName("copywriting_content")
    public final String content = "";

    @SerializedName("left_button")
    public final JumpButtonModel leftButton = new JumpButtonModel();

    @SerializedName("right_button")
    public final JumpButtonModel rightButton = new JumpButtonModel();

    public static final class JumpButtonModel {

        @SerializedName("text")
        public String text = "";

        @SerializedName("target")
        public String target = "";

        public final String LIZ() {
            return this.target;
        }

        public final String LIZIZ() {
            return this.text;
        }
    }

    public final String LIZ() {
        return this.content;
    }

    public final JumpButtonModel LIZIZ() {
        return this.leftButton;
    }

    public final JumpButtonModel LIZJ() {
        return this.rightButton;
    }

    public final String LIZLLL() {
        return this.title;
    }
}
