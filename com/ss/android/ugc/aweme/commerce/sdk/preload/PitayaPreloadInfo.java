package com.ss.android.ugc.aweme.commerce.sdk.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class PitayaPreloadInfo implements Serializable {

    @SerializedName("aweme_id")
    public final String aid;

    @SerializedName("delay_time")
    public final int delayTime;

    @SerializedName("need_preoload")
    public final Boolean needPreload;

    public final String getAid() {
        return this.aid;
    }

    public final int getDelayTime() {
        return this.delayTime;
    }

    public final Boolean getNeedPreload() {
        return this.needPreload;
    }
}
