package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class Tag {

    @SerializedName("bottom_right_text")
    public final String bottomRightText;

    @SerializedName("top_right_text")
    public final String topRightText;

    public final String getBottomRightText() {
        return this.bottomRightText;
    }

    public final String getTopRightText() {
        return this.topRightText;
    }

    public Tag(String str, String str2) {
        this.topRightText = str;
        this.bottomRightText = str2;
    }
}
