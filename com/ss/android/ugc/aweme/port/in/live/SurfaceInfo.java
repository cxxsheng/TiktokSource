package com.ss.android.ugc.aweme.port.in.live;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SurfaceInfo {
    public final int LIZ;
    public final Surface LIZIZ;
    public final SurfaceTexture LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceInfo)) {
            return false;
        }
        SurfaceInfo surfaceInfo = (SurfaceInfo) obj;
        return this.LIZ == surfaceInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, surfaceInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, surfaceInfo.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        SurfaceTexture surfaceTexture = this.LIZJ;
        return iHashCode + (surfaceTexture == null ? 0 : surfaceTexture.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceInfo(oesTex=");
        sb.append(this.LIZ);
        sb.append(", surface=");
        sb.append(this.LIZIZ);
        sb.append(", surfaceTexture=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SurfaceTexture getSurfaceTexture() {
        return this.LIZJ;
    }

    public SurfaceInfo(int i, Surface surface, SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LIZ = i;
        this.LIZIZ = surface;
        this.LIZJ = surfaceTexture;
    }
}
