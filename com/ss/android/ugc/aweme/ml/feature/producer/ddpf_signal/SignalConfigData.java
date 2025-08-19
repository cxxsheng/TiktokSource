package com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class SignalConfigData {
    public boolean needFeature;
    public boolean needNotify;
    public boolean needSignal;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needSignal), Boolean.valueOf(this.needFeature), Boolean.valueOf(this.needNotify)};
    }

    public final SignalConfigData copy(boolean z, boolean z2, boolean z3) {
        return new SignalConfigData(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SignalConfigData) {
            return CheckNpe.checkEqual(((SignalConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SignalConfigData:%s,%s,%s", getObjects());
    }

    public final boolean getNeedFeature() {
        return this.needFeature;
    }

    public final boolean getNeedNotify() {
        return this.needNotify;
    }

    public final boolean getNeedSignal() {
        return this.needSignal;
    }

    public SignalConfigData() {
        this(false, false, false);
    }

    public final void setNeedFeature(boolean z) {
        this.needFeature = z;
    }

    public final void setNeedNotify(boolean z) {
        this.needNotify = z;
    }

    public final void setNeedSignal(boolean z) {
        this.needSignal = z;
    }

    public SignalConfigData(boolean z, boolean z2, boolean z3) {
        this.needSignal = z;
        this.needFeature = z2;
        this.needNotify = z3;
    }
}
