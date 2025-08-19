package com.bytedance.android.livesdkapi.depend.model.broadcast;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class PreviewMockConfig {

    @SerializedName("height")
    public final int height;

    @SerializedName("leftMargin")
    public final int leftMargin;

    @SerializedName("topMargin")
    public final int topMargin;

    @SerializedName("width")
    public final int width;

    public final int getHeight() {
        return this.height;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final int getWidth() {
        return this.width;
    }

    public PreviewMockConfig() {
        this(0, 0, 0, 0);
    }

    public PreviewMockConfig(int i, int i2, int i3, int i4) {
        this.width = i;
        this.height = i2;
        this.leftMargin = i3;
        this.topMargin = i4;
    }
}
