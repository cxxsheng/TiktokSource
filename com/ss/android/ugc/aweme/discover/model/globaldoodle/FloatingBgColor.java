package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public class FloatingBgColor implements Serializable {

    @SerializedName("dark_color")
    public String darkColor;

    @SerializedName("gradient_height")
    public int gradientHeight;

    @SerializedName("light_color")
    public String lightColor;

    @SerializedName("offset")
    public int offset;

    @SerializedName("screen_width")
    public int screenWidth = 375;
}
