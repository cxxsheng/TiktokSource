package com.bytedance.jarvis.scene;

import com.bytedance.jarvis.base.monitor.SceneMonitorConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes21.dex */
public class SpikeAllocationMonitorConfig extends SceneMonitorConfig {
    public int spikeThresholdMB = UserPublishActiveness.INVALID_VALUE;
    public int maxCombo = UserPublishActiveness.INVALID_VALUE;

    public int getMaxCombo() {
        return this.maxCombo;
    }

    public int getSpikeThresholdMB() {
        return this.spikeThresholdMB;
    }

    public void setMaxCombo(int i) {
        this.maxCombo = i;
    }

    public void setSpikeThresholdMB(int i) {
        this.spikeThresholdMB = i;
    }
}
