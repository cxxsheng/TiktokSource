package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes35.dex */
public final class DownloaderConfig {

    @SerializedName("anrLevel")
    public int anrLevel;

    @SerializedName("delayTimeS")
    public int delayTimeS;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("white_list")
    public String[] whiteList = new String[0];

    public final int getAnrLevel() {
        return this.anrLevel;
    }

    public final int getDelayTimeS() {
        return this.delayTimeS;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String[] getWhiteList() {
        return this.whiteList;
    }

    public final void setAnrLevel(int i) {
        this.anrLevel = i;
    }

    public final void setDelayTimeS(int i) {
        this.delayTimeS = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setWhiteList(String[] strArr) {
        this.whiteList = strArr;
    }
}
