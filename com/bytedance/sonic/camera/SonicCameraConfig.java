package com.bytedance.sonic.camera;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCameraConfig {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Size LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SonicCameraConfig) {
            return CheckNpe.checkEqual(((SonicCameraConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SonicCameraConfig:%s,%s,%s,%s", LIZ());
    }

    public final String getDevicePosition() {
        return this.LIZ;
    }

    public final boolean getExact() {
        return this.LIZIZ;
    }

    public SonicCameraConfig(String devicePosition, boolean z, Size resolution, int i) {
        Intrinsics.checkNotNullParameter(devicePosition, "devicePosition");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZ = devicePosition;
        this.LIZIZ = z;
        this.LIZJ = resolution;
        this.LIZLLL = i;
    }
}
