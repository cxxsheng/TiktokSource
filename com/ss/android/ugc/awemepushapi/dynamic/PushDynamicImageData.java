package com.ss.android.ugc.awemepushapi.dynamic;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes23.dex */
public final class PushDynamicImageData extends BasePushDynamicData {

    @SerializedName("gradient_colors")
    public final ArrayList<String> gradientColors;

    @SerializedName("gradient_positions")
    public final ArrayList<Integer> gradientPositions;

    @SerializedName("radius")
    public final ArrayList<Float> radius = new ArrayList<>();

    @SerializedName("border_width")
    public final Float borderWidth = Float.valueOf(0.0f);

    @SerializedName("border_color")
    public final String borderColor = "";

    @SerializedName("background_color")
    public final String background = "";

    @SerializedName("shadow")
    public final PushDynamicShadowInfo shadow = new PushDynamicShadowInfo();

    public final String getBackground() {
        return this.background;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Float getBorderWidth() {
        return this.borderWidth;
    }

    public final ArrayList<String> getGradientColors() {
        return this.gradientColors;
    }

    public final ArrayList<Integer> getGradientPositions() {
        return this.gradientPositions;
    }

    public final ArrayList<Float> getRadius() {
        return this.radius;
    }

    public final PushDynamicShadowInfo getShadow() {
        return this.shadow;
    }
}
