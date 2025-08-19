package com.ss.android.ugc.aweme.discover.presenter.prefetch.hubble;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class TabHubbleSearchPredictConfig implements Serializable {

    @SerializedName("enable")
    public Boolean enable = Boolean.FALSE;

    @SerializedName("predict_valid_search_source")
    public String predictValidSearchSource = "";

    @SerializedName("expire_time")
    public long expireTime = 5;

    @SerializedName("diff_compare_strict_enable")
    public boolean diffCompareStrictEnable = true;

    public final boolean getDiffCompareStrictEnable() {
        return this.diffCompareStrictEnable;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getPredictValidSearchSource() {
        return this.predictValidSearchSource;
    }

    public final void setDiffCompareStrictEnable(boolean z) {
        this.diffCompareStrictEnable = z;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setPredictValidSearchSource(String str) {
        this.predictValidSearchSource = str;
    }
}
