package com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class TeenageModeSetting implements Serializable {
    public boolean minorMode;
    public int minorModeType;
    public int screenTime;

    public final boolean getMinorMode() {
        return this.minorMode;
    }

    public final int getMinorModeType() {
        return this.minorModeType;
    }

    public final int getScreenTime() {
        return this.screenTime;
    }

    public final TeenageModeSetting copy() {
        return new TeenageModeSetting(this.minorMode, this.minorModeType, this.screenTime);
    }

    public final String toStringForLog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("minorMode:");
        sb.append(this.minorMode);
        sb.append(", minorModeType:");
        sb.append(this.minorModeType);
        sb.append(", screenTime:");
        sb.append(this.screenTime);
        return StringBuilderCache.release(sb);
    }

    public final void setMinorMode(boolean z) {
        this.minorMode = z;
    }

    public final void setMinorModeType(int i) {
        this.minorModeType = i;
    }

    public final void setScreenTime(int i) {
        this.screenTime = i;
    }

    public TeenageModeSetting(boolean z, int i, int i2) {
        this.minorMode = z;
        this.minorModeType = i;
        this.screenTime = i2;
    }
}
