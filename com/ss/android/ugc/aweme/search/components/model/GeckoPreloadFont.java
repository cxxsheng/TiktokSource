package com.ss.android.ugc.aweme.search.components.model;

import com.bytedance.ies.bullet.service.base.PreloadFontConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GeckoPreloadFont implements Serializable {

    @SerializedName("serial")
    public boolean serial;

    @SerializedName("url")
    public String url = "";

    @SerializedName("priority")
    public int priority = 1;

    @SerializedName("enableMemory")
    public boolean enableMemory = true;

    @SerializedName("expire")
    public long expire = 600000;

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    public final String getUrl() {
        return this.url;
    }

    public final PreloadFontConfig toPreloadFontConfig() {
        String str = this.url;
        if (str == null) {
            str = "";
        }
        return new PreloadFontConfig(str, this.priority, this.serial, this.enableMemory, this.expire);
    }

    public final void setEnableMemory(boolean z) {
        this.enableMemory = z;
    }

    public final void setExpire(long j) {
        this.expire = j;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setSerial(boolean z) {
        this.serial = z;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
