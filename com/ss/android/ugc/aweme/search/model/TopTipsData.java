package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class TopTipsData implements Serializable {

    @SerializedName("fail_copywriting")
    public String failCopyWriting;

    @SerializedName("finish_copywriting")
    public String finishCopyWriting;

    @SerializedName("finish_icon_dark")
    public String finishIconDark;

    @SerializedName("finish_icon_light")
    public String finishIconLight;

    @SerializedName("loading_copywriting")
    public String loadingCopyWriting;

    public final String getFailCopyWriting() {
        return this.failCopyWriting;
    }

    public final String getFinishCopyWriting() {
        return this.finishCopyWriting;
    }

    public final String getFinishIconDark() {
        return this.finishIconDark;
    }

    public final String getFinishIconLight() {
        return this.finishIconLight;
    }

    public final String getLoadingCopyWriting() {
        return this.loadingCopyWriting;
    }

    public final void setFailCopyWriting(String str) {
        this.failCopyWriting = str;
    }

    public final void setFinishCopyWriting(String str) {
        this.finishCopyWriting = str;
    }

    public final void setFinishIconDark(String str) {
        this.finishIconDark = str;
    }

    public final void setFinishIconLight(String str) {
        this.finishIconLight = str;
    }

    public final void setLoadingCopyWriting(String str) {
        this.loadingCopyWriting = str;
    }
}
