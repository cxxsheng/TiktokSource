package com.ss.android.ugc.playerkit.model;

import java.io.Serializable;

/* loaded from: classes36.dex */
public class AudioEnhanceMetricsInfo implements Serializable {
    public int effectType;
    public LoudNormInfo loudNormInfo;

    public int getEffectType() {
        return this.effectType;
    }

    public LoudNormInfo getLoudNormInfo() {
        return this.loudNormInfo;
    }

    public void setEffectType(int i) {
        this.effectType = i;
    }

    public void setLoudNormInfo(LoudNormInfo loudNormInfo) {
        this.loudNormInfo = loudNormInfo;
    }
}
