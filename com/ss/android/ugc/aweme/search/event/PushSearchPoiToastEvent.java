package com.ss.android.ugc.aweme.search.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PushSearchPoiToastEvent {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PushSearchPoiToastEvent) {
            return CheckNpe.checkEqual(((PushSearchPoiToastEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PushSearchPoiToastEvent:%s,%s", LIZ());
    }

    public PushSearchPoiToastEvent(String data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
    }
}
