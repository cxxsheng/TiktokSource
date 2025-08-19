package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class LimitInfo implements Serializable {

    @SerializedName("enable_frequency_check")
    public final boolean enableFrequencyCheck;

    @SerializedName("frequency_check_key")
    public final String frequencyCheckKey;

    public final boolean getEnableFrequencyCheck() {
        return this.enableFrequencyCheck;
    }

    public final String getFrequencyCheckKey() {
        return this.frequencyCheckKey;
    }

    public LimitInfo() {
        this(false, "default_key");
    }

    public LimitInfo(boolean z, String str) {
        this.enableFrequencyCheck = z;
        this.frequencyCheckKey = str;
    }
}
