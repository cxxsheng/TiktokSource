package com.ss.android.ugc.aweme.shortvideo.record;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CameraZoomInfo {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final List<Integer> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraZoomInfo)) {
            return false;
        }
        CameraZoomInfo cameraZoomInfo = (CameraZoomInfo) obj;
        return this.LIZ == cameraZoomInfo.LIZ && this.LIZIZ == cameraZoomInfo.LIZIZ && this.LIZJ == cameraZoomInfo.LIZJ && Float.compare(this.LIZLLL, cameraZoomInfo.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, cameraZoomInfo.LJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        List<Integer> list = this.LJ;
        return iFloatToIntBits + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraZoomInfo(cameraType=");
        sb.append(this.LIZ);
        sb.append(", supportZoom=");
        sb.append(this.LIZIZ);
        sb.append(", supportSmooth=");
        sb.append(this.LIZJ);
        sb.append(", maxZoom=");
        sb.append(this.LIZLLL);
        sb.append(", ratios=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCameraType() {
        return this.LIZ;
    }

    public final float getMaxZoom() {
        return this.LIZLLL;
    }

    public final List<Integer> getRatios() {
        return this.LJ;
    }

    public final boolean getSupportZoom() {
        return this.LIZIZ;
    }

    public CameraZoomInfo(int i, boolean z, boolean z2, float f, List<Integer> list) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = f;
        this.LJ = list;
    }
}
