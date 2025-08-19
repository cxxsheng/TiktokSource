package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class CommonInfoCommonProp implements Serializable {

    @SerializedName("bg_config")
    public final BackgroundConfig bgConfig;

    @SerializedName("log_info")
    public final Map<String, Object> logInfo;

    public final BackgroundConfig getBgConfig() {
        return this.bgConfig;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }
}
