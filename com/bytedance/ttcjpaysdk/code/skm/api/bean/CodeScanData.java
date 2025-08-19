package com.bytedance.ttcjpaysdk.code.skm.api.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CodeScanData {
    public final int LIZ;
    public final String enterFrom;
    public final String scanFrom;

    public final Object[] LIZ() {
        return new Object[]{this.scanFrom, Integer.valueOf(this.LIZ), this.enterFrom};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CodeScanData) {
            return CheckNpe.checkEqual(((CodeScanData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CodeScanData:%s,%s,%s", LIZ());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getScanFrom() {
        return this.scanFrom;
    }

    public CodeScanData(String scanFrom, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(scanFrom, "scanFrom");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.scanFrom = scanFrom;
        this.LIZ = i;
        this.enterFrom = enterFrom;
    }
}
