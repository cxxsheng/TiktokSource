package com.ss.android.ugc.aweme.socialnotice.innerpush;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class ExtTagColorSocialInteractionConfig implements Serializable {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("text_color")
    public final String textColor;

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public ExtTagColorSocialInteractionConfig() {
        this(null, null);
    }

    public ExtTagColorSocialInteractionConfig(String str, String str2) {
        this.textColor = str;
        this.bgColor = str2;
    }
}
