package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1145130fnQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class PopupContainer {
    public static final C1145130fnQ Companion = new Object() { // from class: X.0fnQ
    };

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("height")
    public final int height;

    @SerializedName("is_out_side_cancel")
    public final boolean isOutSideCancel;

    @SerializedName("style")
    public final int style;

    @SerializedName("url")
    public final String url;

    @SerializedName("width")
    public final int width;

    public final String getBgColor() {
        return this.bgColor;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isOutSideCancel() {
        return this.isOutSideCancel;
    }

    public PopupContainer() {
        this(0, null, 0, 0, false, null);
    }

    public PopupContainer(int i, String str, int i2, int i3, boolean z, String str2) {
        this.style = i;
        this.url = str;
        this.width = i2;
        this.height = i3;
        this.isOutSideCancel = z;
        this.bgColor = str2;
    }
}
