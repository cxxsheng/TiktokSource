package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class AnrMglPreloadConfig {

    @SerializedName("anr_level")
    public int anrLevel;

    @SerializedName("enable")
    public boolean enable;

    public final int getAnrLevel() {
        return this.anrLevel;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setAnrLevel(int i) {
        this.anrLevel = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
