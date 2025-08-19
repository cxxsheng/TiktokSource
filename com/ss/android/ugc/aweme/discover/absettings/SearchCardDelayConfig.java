package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchCardDelayConfig implements Serializable {

    @SerializedName("hotspotCardDelay")
    public int hotspotCardDelay;

    @SerializedName("lynxVideoCardDelay")
    public int lynxVideoCardDelay;

    @SerializedName("videoCardDelay")
    public int videoCardDelay;

    public final int getHotspotCardDelay() {
        return this.hotspotCardDelay;
    }

    public final int getLynxVideoCardDelay() {
        return this.lynxVideoCardDelay;
    }

    public final int getVideoCardDelay() {
        return this.videoCardDelay;
    }

    public final void setHotspotCardDelay(int i) {
        this.hotspotCardDelay = i;
    }

    public final void setLynxVideoCardDelay(int i) {
        this.lynxVideoCardDelay = i;
    }

    public final void setVideoCardDelay(int i) {
        this.videoCardDelay = i;
    }
}
