package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class ControllerListenerConfig {

    @SerializedName("auto_clear")
    public Boolean autoClear;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("force_run_in_sub_thread")
    public Boolean forceRunInSubThread;

    @SerializedName("max_size")
    public Integer maxSize;

    @SerializedName("use_opt_hash_map")
    public Boolean useOptHashMap;

    public final Boolean getAutoClear() {
        return this.autoClear;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getForceRunInSubThread() {
        return this.forceRunInSubThread;
    }

    public final Integer getMaxSize() {
        return this.maxSize;
    }

    public final Boolean getUseOptHashMap() {
        return this.useOptHashMap;
    }

    public ControllerListenerConfig() {
        Boolean bool = Boolean.FALSE;
        this.enable = bool;
        this.maxSize = 0;
        this.autoClear = bool;
        this.forceRunInSubThread = bool;
        this.useOptHashMap = bool;
    }

    public final void setAutoClear(Boolean bool) {
        this.autoClear = bool;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setForceRunInSubThread(Boolean bool) {
        this.forceRunInSubThread = bool;
    }

    public final void setMaxSize(Integer num) {
        this.maxSize = num;
    }

    public final void setUseOptHashMap(Boolean bool) {
        this.useOptHashMap = bool;
    }
}
