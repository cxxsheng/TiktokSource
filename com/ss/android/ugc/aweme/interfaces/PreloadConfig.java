package com.ss.android.ugc.aweme.interfaces;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes3.dex */
public class PreloadConfig {
    public final String sceneName;
    public int stepLength = LivePhotoEditExperiments.DEFAULT;
    public long interval = 100;

    public long getInterval() {
        return this.interval;
    }

    public String getSceneName() {
        return this.sceneName;
    }

    public int getStepLength() {
        return this.stepLength;
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    public void setStepLength(int i) {
        this.stepLength = i;
    }

    public PreloadConfig(String str) {
        this.sceneName = str;
    }
}
