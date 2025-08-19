package com.bytedance.pitaya.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PTYCepCallbackConfig {
    public final boolean concurrencySafe;
    public final boolean passAllInfo;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.passAllInfo), Boolean.valueOf(this.concurrencySafe)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PTYCepCallbackConfig) {
            return CheckNpe.checkEqual(((PTYCepCallbackConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PTYCepCallbackConfig:%s,%s", LIZ());
    }

    public final boolean getConcurrencySafe() {
        return this.concurrencySafe;
    }

    public final boolean getPassAllInfo() {
        return this.passAllInfo;
    }

    public PTYCepCallbackConfig(boolean z, boolean z2) {
        this.passAllInfo = z;
        this.concurrencySafe = z2;
    }
}
