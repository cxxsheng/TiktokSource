package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AppLogEventLengthLimitConfig {
    public final boolean customHeaderControl;
    public final boolean eventParamsControl;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.customHeaderControl), Boolean.valueOf(this.eventParamsControl)};
    }

    public final AppLogEventLengthLimitConfig copy(boolean z, boolean z2) {
        return new AppLogEventLengthLimitConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppLogEventLengthLimitConfig) {
            return CheckNpe.checkEqual(((AppLogEventLengthLimitConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AppLogEventLengthLimitConfig:%s,%s", getObjects());
    }

    public final boolean getCustomHeaderControl() {
        return this.customHeaderControl;
    }

    public final boolean getEventParamsControl() {
        return this.eventParamsControl;
    }

    public AppLogEventLengthLimitConfig() {
        this(false, false);
    }

    public AppLogEventLengthLimitConfig(boolean z, boolean z2) {
        this.customHeaderControl = z;
        this.eventParamsControl = z2;
    }
}
