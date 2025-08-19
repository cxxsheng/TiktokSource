package com.ss.android.ugc.aweme.search.components.model;

import com.bytedance.ies.bullet.service.base.PreloadJsConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GeckoPreloadJs implements Serializable {

    @SerializedName("url")
    public String url = "";

    @SerializedName("priority")
    public int priority = 1;

    @SerializedName("serial")
    public boolean serial = true;

    @SerializedName("enableMemory")
    public boolean enableMemory = true;

    @SerializedName("memoryPriority")
    public String memoryPriority = "";

    @SerializedName("expire")
    public long expire = 600000;

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final String getMemoryPriority() {
        return this.memoryPriority;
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

    public final PreloadJsConfig toPreloadJsConfig() {
        String str = this.url;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        int i = this.priority;
        boolean z = this.serial;
        boolean z2 = this.enableMemory;
        String str3 = this.memoryPriority;
        if (str3 != null) {
            str2 = str3;
        }
        return new PreloadJsConfig(str, i, z, z2, str2, this.expire);
    }

    public final void setEnableMemory(boolean z) {
        this.enableMemory = z;
    }

    public final void setExpire(long j) {
        this.expire = j;
    }

    public final void setMemoryPriority(String str) {
        this.memoryPriority = str;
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
