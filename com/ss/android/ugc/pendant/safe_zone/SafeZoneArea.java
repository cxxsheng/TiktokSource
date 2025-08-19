package com.ss.android.ugc.pendant.safe_zone;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SafeZoneArea {
    public Float LIZ;
    public Float LIZIZ;
    public Float LIZJ;
    public Float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeZoneArea)) {
            return false;
        }
        SafeZoneArea safeZoneArea = (SafeZoneArea) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) safeZoneArea.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) safeZoneArea.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) safeZoneArea.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) safeZoneArea.LIZLLL);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LIZLLL;
        return iHashCode3 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeZoneArea(leftTopMargin=");
        sb.append(this.LIZ);
        sb.append(", rightTopMargin=");
        sb.append(this.LIZIZ);
        sb.append(", leftBottomMargin=");
        sb.append(this.LIZJ);
        sb.append(", rightBottomMargin=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SafeZoneArea() {
        this(null, null, null, null);
    }

    public SafeZoneArea(Float f, Float f2, Float f3, Float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
