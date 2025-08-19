package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AISettingConfig implements Serializable {

    @SerializedName("log_data")
    public LogData logData;

    public final LogData getLogData() {
        return this.logData;
    }

    public final void setLogData(LogData logData) {
        this.logData = logData;
    }
}
