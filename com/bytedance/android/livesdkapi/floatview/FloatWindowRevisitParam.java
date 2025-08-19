package com.bytedance.android.livesdkapi.floatview;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FloatWindowRevisitParam {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public FloatWindowRevisitParam() {
        this(null, 0L, null, null, null, 31, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FloatWindowRevisitParam) {
            return CheckNpe.checkEqual(((FloatWindowRevisitParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatWindowRevisitParam:%s,%s,%s,%s,%s", LIZ());
    }

    public FloatWindowRevisitParam(String revisitWindowsType, long j, String initialPage, String isMiniWindowAutoPlay, String triggerScene, int i, DefaultConstructorMarker defaultConstructorMarker) {
        revisitWindowsType = (i & 1) != 0 ? "" : revisitWindowsType;
        j = (i & 2) != 0 ? 0L : j;
        initialPage = (i & 4) != 0 ? "" : initialPage;
        isMiniWindowAutoPlay = (i & 8) != 0 ? "0" : isMiniWindowAutoPlay;
        triggerScene = (i & 16) != 0 ? "" : triggerScene;
        Intrinsics.checkNotNullParameter(revisitWindowsType, "revisitWindowsType");
        Intrinsics.checkNotNullParameter(initialPage, "initialPage");
        Intrinsics.checkNotNullParameter(isMiniWindowAutoPlay, "isMiniWindowAutoPlay");
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        this.LIZ = revisitWindowsType;
        this.LIZIZ = j;
        this.LIZJ = initialPage;
        this.LIZLLL = isMiniWindowAutoPlay;
        this.LJ = triggerScene;
    }
}
