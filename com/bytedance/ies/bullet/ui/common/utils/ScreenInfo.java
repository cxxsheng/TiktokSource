package com.bytedance.ies.bullet.ui.common.utils;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class ScreenInfo {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScreenInfo) {
            return CheckNpe.checkEqual(((ScreenInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScreenInfo:%s,%s", LIZ());
    }

    public final int getHeight() {
        return this.LIZIZ;
    }

    public ScreenInfo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
