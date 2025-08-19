package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class AdStyleTemplateData implements Serializable {

    @SerializedName("animation_type")
    public int animationType;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("learn_more_bg_color")
    public String learnMoreBgColor;

    public final int getAnimationType() {
        return this.animationType;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getLearnMoreBgColor() {
        return this.learnMoreBgColor;
    }

    public final void setAnimationType(int i) {
        this.animationType = i;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setLearnMoreBgColor(String str) {
        this.learnMoreBgColor = str;
    }
}
