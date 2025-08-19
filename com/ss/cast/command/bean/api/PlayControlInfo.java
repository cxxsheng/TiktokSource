package com.ss.cast.command.bean.api;

import com.byted.cast.common.bean.DanmakuBean;

/* loaded from: classes43.dex */
public class PlayControlInfo {
    public DanmakuBean danmaku;
    public int featureConfig;
    public int inheritConfig;
    public int loopMode;
    public boolean mute;
    public int shuffle;
    public int skip;
    public float speed;
    public int stretch;

    public DanmakuBean getDanmaku() {
        return this.danmaku;
    }

    public int getFeatureConfig() {
        return this.featureConfig;
    }

    public int getInheritConfig() {
        return this.inheritConfig;
    }

    public int getLoopMode() {
        return this.loopMode;
    }

    public int getShuffle() {
        return this.shuffle;
    }

    public int getSkip() {
        return this.skip;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getStretch() {
        return this.stretch;
    }

    public boolean isMute() {
        return this.mute;
    }

    public void setDanmaku(DanmakuBean danmakuBean) {
        this.danmaku = danmakuBean;
    }

    public void setFeatureConfig(int i) {
        this.featureConfig = i;
    }

    public void setInheritConfig(int i) {
        this.inheritConfig = i;
    }

    public void setLoopMode(int i) {
        this.loopMode = i;
    }

    public void setMute(boolean z) {
        this.mute = z;
    }

    public void setShuffle(int i) {
        this.shuffle = i;
    }

    public void setSkip(int i) {
        this.skip = i;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setStretch(int i) {
        this.stretch = i;
    }
}
