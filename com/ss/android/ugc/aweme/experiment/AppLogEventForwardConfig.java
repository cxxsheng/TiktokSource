package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AppLogEventForwardConfig {
    public final boolean downgrade;
    public final boolean enable;
    public final int sampling;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.sampling), Boolean.valueOf(this.downgrade)};
    }

    public final AppLogEventForwardConfig copy(boolean z, int i, boolean z2) {
        return new AppLogEventForwardConfig(z, i, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppLogEventForwardConfig) {
            return CheckNpe.checkEqual(((AppLogEventForwardConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AppLogEventForwardConfig:%s,%s,%s", getObjects());
    }

    public final boolean getDowngrade() {
        return this.downgrade;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getSampling() {
        return this.sampling;
    }

    public AppLogEventForwardConfig() {
        this(false, 100, true);
    }

    public AppLogEventForwardConfig(boolean z, int i, boolean z2) {
        this.enable = z;
        this.sampling = i;
        this.downgrade = z2;
    }
}
