package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiSearchBackgroundConfig implements Serializable {

    @SerializedName("gradient_light")
    public AiSearchGradientBackgroundConfig gradient;

    @SerializedName("gradient_dark")
    public AiSearchGradientBackgroundConfig gradientDark;

    @SerializedName("image_light")
    public AiSearchImageBackgroundConfig image;

    @SerializedName("image_dark")
    public AiSearchImageBackgroundConfig imageDark;

    public final AiSearchGradientBackgroundConfig getGradient() {
        return this.gradient;
    }

    public final AiSearchGradientBackgroundConfig getGradientDark() {
        return this.gradientDark;
    }

    public final AiSearchImageBackgroundConfig getImage() {
        return this.image;
    }

    public final AiSearchImageBackgroundConfig getImageDark() {
        return this.imageDark;
    }

    public final void setGradient(AiSearchGradientBackgroundConfig aiSearchGradientBackgroundConfig) {
        this.gradient = aiSearchGradientBackgroundConfig;
    }

    public final void setGradientDark(AiSearchGradientBackgroundConfig aiSearchGradientBackgroundConfig) {
        this.gradientDark = aiSearchGradientBackgroundConfig;
    }

    public final void setImage(AiSearchImageBackgroundConfig aiSearchImageBackgroundConfig) {
        this.image = aiSearchImageBackgroundConfig;
    }

    public final void setImageDark(AiSearchImageBackgroundConfig aiSearchImageBackgroundConfig) {
        this.imageDark = aiSearchImageBackgroundConfig;
    }
}
