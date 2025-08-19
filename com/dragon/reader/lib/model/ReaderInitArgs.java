package com.dragon.reader.lib.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes43.dex */
public final class ReaderInitArgs {
    public final boolean LIZ;
    public final Throwable LIZIZ;
    public final boolean isInitSuccess;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.isInitSuccess), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReaderInitArgs) {
            return CheckNpe.checkEqual(((ReaderInitArgs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReaderInitArgs:%s,%s,%s", LIZ());
    }

    public final boolean isInitSuccess() {
        return this.isInitSuccess;
    }

    public ReaderInitArgs(boolean z, Throwable th, boolean z2) {
        this.LIZ = z;
        this.isInitSuccess = z2;
        this.LIZIZ = th;
    }
}
