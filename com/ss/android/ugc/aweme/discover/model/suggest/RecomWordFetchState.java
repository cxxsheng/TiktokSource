package com.ss.android.ugc.aweme.discover.model.suggest;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecomWordFetchState {
    public final int index;
    public final RecomWordFetchStage stage;
    public final long timestampInNanoSeconds;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.index), this.stage, Long.valueOf(this.timestampInNanoSeconds)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecomWordFetchState) {
            return CheckNpe.checkEqual(((RecomWordFetchState) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecomWordFetchState:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.index;
    }

    public final RecomWordFetchStage LIZJ() {
        return this.stage;
    }

    public final long getTimestampInNanoSeconds() {
        return this.timestampInNanoSeconds;
    }

    public RecomWordFetchState(int i, RecomWordFetchStage stage, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 1) != 0 ? -1 : i;
        j = (i2 & 4) != 0 ? System.nanoTime() : j;
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.index = i;
        this.stage = stage;
        this.timestampInNanoSeconds = j;
    }
}
