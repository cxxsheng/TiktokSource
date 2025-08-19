package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class BlankInfo implements Serializable {

    @SerializedName("height")
    public int height;

    @SerializedName("screen_width")
    public int screenWidth = 375;

    public final int getHeight() {
        return this.height;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setScreenWidth(int i) {
        this.screenWidth = i;
    }
}
