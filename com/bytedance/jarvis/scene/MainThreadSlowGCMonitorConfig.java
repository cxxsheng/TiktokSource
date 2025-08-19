package com.bytedance.jarvis.scene;

import com.bytedance.jarvis.base.monitor.SceneMonitorConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes21.dex */
public class MainThreadSlowGCMonitorConfig extends SceneMonitorConfig {
    public int slowGCThresholdMs = UserPublishActiveness.INVALID_VALUE;

    public int getSlowGCThresholdMs() {
        return this.slowGCThresholdMs;
    }

    public void setSlowGCThresholdMs(int i) {
        this.slowGCThresholdMs = i;
    }
}
