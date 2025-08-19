package com.ss.android.ugc.aweme.search.components.model;

import com.bytedance.ies.bullet.service.base.PreloadImageConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GeckoPreloadImage implements Serializable {

    @SerializedName("enableMemory")
    public boolean enableMemory;

    @SerializedName("serial")
    public boolean serial;

    @SerializedName("url")
    public String url = "";

    @SerializedName("priority")
    public int priority = 1;

    public final boolean getEnableMemory() {
        return this.enableMemory;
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

    public final PreloadImageConfig toPreloadImageConfig() {
        String str = this.url;
        if (str == null) {
            str = "";
        }
        return new PreloadImageConfig(str, this.priority, this.serial, this.enableMemory);
    }

    public final void setEnableMemory(boolean z) {
        this.enableMemory = z;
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
