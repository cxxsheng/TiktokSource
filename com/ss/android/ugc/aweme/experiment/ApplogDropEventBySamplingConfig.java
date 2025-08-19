package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public final class ApplogDropEventBySamplingConfig {

    @SerializedName("featureEnable")
    public boolean featureEnable;

    @SerializedName("mainThreadEnable")
    public boolean mainThreadEnable;

    @SerializedName("strategy")
    public int strategy = -1;

    @SerializedName("event_white_list")
    public String[] eventWhiteList = new String[0];

    public final String[] getEventWhiteList() {
        return this.eventWhiteList;
    }

    public final boolean getFeatureEnable() {
        return this.featureEnable;
    }

    public final boolean getMainThreadEnable() {
        return this.mainThreadEnable;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public final void setEventWhiteList(String[] strArr) {
        this.eventWhiteList = strArr;
    }

    public final void setFeatureEnable(boolean z) {
        this.featureEnable = z;
    }

    public final void setMainThreadEnable(boolean z) {
        this.mainThreadEnable = z;
    }

    public final void setStrategy(int i) {
        this.strategy = i;
    }
}
