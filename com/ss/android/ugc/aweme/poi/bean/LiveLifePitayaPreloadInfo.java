package com.ss.android.ugc.aweme.poi.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class LiveLifePitayaPreloadInfo implements Serializable {

    @SerializedName("aweme_id")
    public final String aid;

    @SerializedName("delay_time")
    public final int delayTime;

    @SerializedName("need_preoload")
    public final Boolean needPreload;

    @SerializedName("pitaya_version")
    public String version = "";

    @SerializedName("source")
    public String source = "";

    public final String getAid() {
        return this.aid;
    }

    public final int getDelayTime() {
        return this.delayTime;
    }

    public final Boolean getNeedPreload() {
        return this.needPreload;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
