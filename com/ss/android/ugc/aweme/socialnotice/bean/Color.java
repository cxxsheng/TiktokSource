package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class Color implements Serializable {

    @SerializedName("dark_color")
    public String darkColor;

    @SerializedName("light_color")
    public String lightColor;

    public final String getDarkColor() {
        return this.darkColor;
    }

    public final String getLightColor() {
        return this.lightColor;
    }

    public final void setDarkColor(String str) {
        this.darkColor = str;
    }

    public final void setLightColor(String str) {
        this.lightColor = str;
    }
}
