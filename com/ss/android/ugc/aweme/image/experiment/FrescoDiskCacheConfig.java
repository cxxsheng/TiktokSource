package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class FrescoDiskCacheConfig {

    @SerializedName("max_size")
    public Integer maxSize = 40;

    @SerializedName("clear_interval")
    public Long clearInterval = 1L;

    @SerializedName("delay")
    public Integer delay = 0;

    @SerializedName("enable")
    public Boolean enable = Boolean.FALSE;

    public final Long getClearInterval() {
        return this.clearInterval;
    }

    public final Integer getDelay() {
        return this.delay;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Integer getMaxSize() {
        return this.maxSize;
    }

    public final void setClearInterval(Long l) {
        this.clearInterval = l;
    }

    public final void setDelay(Integer num) {
        this.delay = num;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setMaxSize(Integer num) {
        this.maxSize = num;
    }
}
