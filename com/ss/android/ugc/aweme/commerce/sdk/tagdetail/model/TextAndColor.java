package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class TextAndColor implements Serializable {

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }
}
