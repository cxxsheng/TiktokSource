package com.bytedance.jarvis.core.scene.monitor;

import com.bytedance.jarvis.base.monitor.SceneMonitorConfig;

/* loaded from: classes21.dex */
public class ANRRiskMonitorConfig extends SceneMonitorConfig {
    public int riskLevelBegin;
    public int riskLevelEnd;
    public int riskLevelRaiseDelay;

    public int getRiskLevelBegin() {
        return this.riskLevelBegin;
    }

    public int getRiskLevelEnd() {
        return this.riskLevelEnd;
    }

    public int getRiskLevelRaiseDelay() {
        return this.riskLevelRaiseDelay;
    }

    public void setRiskLevelBegin(int i) {
        this.riskLevelBegin = i;
    }

    public void setRiskLevelEnd(int i) {
        this.riskLevelEnd = i;
    }

    public void setRiskLevelRaiseDelay(int i) {
        this.riskLevelRaiseDelay = i;
    }
}
