package com.ss.android.ugc.aweme.search.components.model;

import com.bytedance.ies.bullet.service.base.PreloadGeckoChannelConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GeckoPreloadChannel implements Serializable {

    @SerializedName("channel")
    public String channel = "";

    @SerializedName("priority")
    public int priority = 1;

    @SerializedName("serial")
    public boolean serial;

    public final String getChannel() {
        return this.channel;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    public final PreloadGeckoChannelConfig toPreloadGeckoChannelConfig() {
        String str = this.channel;
        if (str == null) {
            str = "";
        }
        return new PreloadGeckoChannelConfig(str, this.priority, this.serial);
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setSerial(boolean z) {
        this.serial = z;
    }
}
