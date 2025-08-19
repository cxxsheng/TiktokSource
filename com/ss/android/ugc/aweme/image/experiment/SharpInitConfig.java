package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class SharpInitConfig {

    @SerializedName("algorithmType")
    public Integer algorithmType = 0;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("enable_sharp_opt")
    public Boolean enableSharpOpt;

    @SerializedName("pool_size")
    public Integer poolSize;

    @SerializedName("task_nums")
    public Integer taskNums;

    public final Integer getAlgorithmType() {
        return this.algorithmType;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getEnableSharpOpt() {
        return this.enableSharpOpt;
    }

    public final Integer getPoolSize() {
        return this.poolSize;
    }

    public final Integer getTaskNums() {
        return this.taskNums;
    }

    public SharpInitConfig() {
        Boolean bool = Boolean.FALSE;
        this.enable = bool;
        this.poolSize = 0;
        this.enableSharpOpt = bool;
        this.taskNums = 0;
    }

    public final void setAlgorithmType(Integer num) {
        this.algorithmType = num;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableSharpOpt(Boolean bool) {
        this.enableSharpOpt = bool;
    }

    public final void setPoolSize(Integer num) {
        this.poolSize = num;
    }

    public final void setTaskNums(Integer num) {
        this.taskNums = num;
    }
}
