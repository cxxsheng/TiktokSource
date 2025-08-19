package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PopupBodyInfo implements Serializable {

    @SerializedName("middle_text")
    public final String middleText;

    @SerializedName("primary_text")
    public final TextStruct primaryText;

    @SerializedName("top_small_text")
    public final String topSmallText;

    public final String getMiddleText() {
        return this.middleText;
    }

    public final TextStruct getPrimaryText() {
        return this.primaryText;
    }

    public final String getTopSmallText() {
        return this.topSmallText;
    }

    public PopupBodyInfo() {
        this(null, null, null);
    }

    public PopupBodyInfo(String str, String str2, TextStruct textStruct) {
        this.topSmallText = str;
        this.middleText = str2;
        this.primaryText = textStruct;
    }
}
