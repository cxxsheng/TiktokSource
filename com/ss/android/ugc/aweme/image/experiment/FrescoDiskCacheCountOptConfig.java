package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class FrescoDiskCacheCountOptConfig {

    @SerializedName("auto_clear")
    public Boolean autoClear;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("max_size")
    public Integer maxSize;

    public final Boolean getAutoClear() {
        return this.autoClear;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Integer getMaxSize() {
        return this.maxSize;
    }

    public FrescoDiskCacheCountOptConfig() {
        Boolean bool = Boolean.FALSE;
        this.enable = bool;
        this.maxSize = 0;
        this.autoClear = bool;
    }

    public final void setAutoClear(Boolean bool) {
        this.autoClear = bool;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setMaxSize(Integer num) {
        this.maxSize = num;
    }
}
