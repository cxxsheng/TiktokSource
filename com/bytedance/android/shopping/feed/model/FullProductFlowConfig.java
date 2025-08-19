package com.bytedance.android.shopping.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FullProductFlowConfig implements Serializable {

    @SerializedName("disable_divert")
    public Boolean disableDivert;

    @SerializedName("enable_immersive_layout")
    public Boolean enabled;
    public boolean isActivityMode;

    @SerializedName("enable_white_background")
    public Boolean isWhiteBackground;

    public final Boolean getDisableDivert() {
        return this.disableDivert;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final boolean isActivityMode() {
        return this.isActivityMode;
    }

    public final Boolean isWhiteBackground() {
        return this.isWhiteBackground;
    }

    public FullProductFlowConfig() {
        Boolean bool = Boolean.FALSE;
        this.enabled = bool;
        this.disableDivert = bool;
        this.isWhiteBackground = bool;
        this.isActivityMode = true;
    }

    public final void setActivityMode(boolean z) {
        this.isActivityMode = z;
    }

    public final void setDisableDivert(Boolean bool) {
        this.disableDivert = bool;
    }

    public final void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public final void setWhiteBackground(Boolean bool) {
        this.isWhiteBackground = bool;
    }
}
