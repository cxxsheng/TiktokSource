package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class PandaNetworkLogSettingsConfig {

    @SerializedName("others_log")
    public final boolean othersLogEnabled;

    @SerializedName("request_url")
    public final boolean requestUrlEnabled;

    public final boolean getOthersLogEnabled() {
        return this.othersLogEnabled;
    }

    public final boolean getRequestUrlEnabled() {
        return this.requestUrlEnabled;
    }

    public PandaNetworkLogSettingsConfig() {
        this(true, false);
    }

    public PandaNetworkLogSettingsConfig(boolean z, boolean z2) {
        this.requestUrlEnabled = z;
        this.othersLogEnabled = z2;
    }
}
