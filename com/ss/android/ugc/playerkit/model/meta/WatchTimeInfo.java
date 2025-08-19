package com.ss.android.ugc.playerkit.model.meta;

import java.io.Serializable;

/* loaded from: classes36.dex */
public class WatchTimeInfo implements Serializable {
    public String paramA;
    public String paramB;
    public String paramC;
    public String paramD;
    public int threshold;

    public String getParamA() {
        return this.paramA;
    }

    public String getParamB() {
        return this.paramB;
    }

    public String getParamC() {
        return this.paramC;
    }

    public String getParamD() {
        return this.paramD;
    }

    public int getThreshold() {
        return this.threshold;
    }

    public WatchTimeInfo(String str, String str2, String str3, String str4, int i) {
        this.paramA = str;
        this.paramB = str2;
        this.paramC = str3;
        this.paramD = str4;
        this.threshold = i;
    }
}
