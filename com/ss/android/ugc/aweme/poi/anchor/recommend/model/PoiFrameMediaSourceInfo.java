package com.ss.android.ugc.aweme.poi.anchor.recommend.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PoiFrameMediaSourceInfo {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiFrameMediaSourceInfo) {
            return CheckNpe.checkEqual(((PoiFrameMediaSourceInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiFrameMediaSourceInfo:%s,%s,%s,%s", LIZ());
    }

    public PoiFrameMediaSourceInfo(String path, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
