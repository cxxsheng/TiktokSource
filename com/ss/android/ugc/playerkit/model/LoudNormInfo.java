package com.ss.android.ugc.playerkit.model;

import java.io.Serializable;

/* loaded from: classes36.dex */
public class LoudNormInfo implements Serializable {
    public int channelNum;
    public float loudness;
    public float loudnessHp;
    public float loudnessOri;
    public String version;

    public int getChannelNum() {
        return this.channelNum;
    }

    public float getLoudness() {
        return this.loudness;
    }

    public float getLoudnessHp() {
        return this.loudnessHp;
    }

    public float getLoudnessOri() {
        return this.loudnessOri;
    }

    public String getVersion() {
        return this.version;
    }

    public void setChannelNum(int i) {
        this.channelNum = i;
    }

    public void setLoudness(float f) {
        this.loudness = f;
    }

    public void setLoudnessHp(float f) {
        this.loudnessHp = f;
    }

    public void setLoudnessOri(float f) {
        this.loudnessOri = f;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
