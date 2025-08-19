package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes21.dex */
public final class BindCoreProcessConfig {
    public int config;
    public int priority = UserPublishActiveness.INVALID_VALUE;
    public float threadCountFactor = 1.0f;

    public final int getConfig() {
        return this.config;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final float getThreadCountFactor() {
        return this.threadCountFactor;
    }

    public final void setConfig(int i) {
        this.config = i;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setThreadCountFactor(float f) {
        this.threadCountFactor = f;
    }
}
