package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes10.dex */
public final class EditCoverConfig {

    @SerializedName("cover_height")
    public final int height;

    @SerializedName("cover_width")
    public final int width;

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public EditCoverConfig() {
        this(540, 960);
    }

    public EditCoverConfig(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
