package com.ss.android.ugc.aweme.qrcode.plugin.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DecodeSetting {
    public final boolean enableMonitor;
    public final int endTime;
    public final int startTime;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.startTime), Integer.valueOf(this.endTime), Boolean.valueOf(this.enableMonitor)};
    }

    public final DecodeSetting copy(int i, int i2, boolean z) {
        return new DecodeSetting(i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DecodeSetting) {
            return CheckNpe.checkEqual(((DecodeSetting) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DecodeSetting:%s,%s,%s", getObjects());
    }

    public final boolean getEnableMonitor() {
        return this.enableMonitor;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public DecodeSetting(int i, int i2, boolean z) {
        this.startTime = i;
        this.endTime = i2;
        this.enableMonitor = z;
    }
}
