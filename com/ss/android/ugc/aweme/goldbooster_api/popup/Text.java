package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1145260fnd;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes19.dex */
public final class Text {
    public static final C1145260fnd Companion = new Object() { // from class: X.0fnd
    };

    @SerializedName("color")
    public final String color;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("highlight_bg_color")
    public final String highlightBgColor;

    @SerializedName("highlight_color")
    public final String highlightColor;

    @SerializedName("max_line")
    public final int maxLine;

    @SerializedName("size")
    public final int size;

    @SerializedName("typeface")
    public final String typeface;

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHighlightBgColor() {
        return this.highlightBgColor;
    }

    public final String getHighlightColor() {
        return this.highlightColor;
    }

    public final int getMaxLine() {
        return this.maxLine;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getTypeface() {
        return this.typeface;
    }

    public Text() {
        this(null, 0, null, 1, null, null, null);
    }

    public Text(String str, int i, String str2, int i2, String str3, String str4, String str5) {
        this.color = str;
        this.size = i;
        this.content = str2;
        this.maxLine = i2;
        this.highlightColor = str3;
        this.highlightBgColor = str4;
        this.typeface = str5;
    }
}
