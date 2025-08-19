package com.bytedance.creativex.recorder.camera.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraChangedLogEvent {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraChangedLogEvent)) {
            return false;
        }
        CameraChangedLogEvent cameraChangedLogEvent = (CameraChangedLogEvent) obj;
        return this.LIZ == cameraChangedLogEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, cameraChangedLogEvent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, cameraChangedLogEvent.LIZJ) && Intrinsics.areEqual(this.LIZLLL, cameraChangedLogEvent.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraChangedLogEvent(duration=");
        sb.append(this.LIZ);
        sb.append(", cameraType=");
        sb.append(this.LIZIZ);
        sb.append(", toStatus=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CameraChangedLogEvent(long j, String cameraType, String toStatus, String str) {
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        this.LIZ = j;
        this.LIZIZ = cameraType;
        this.LIZJ = toStatus;
        this.LIZLLL = str;
    }
}
