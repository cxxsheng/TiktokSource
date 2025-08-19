package com.bytedance.android.shopping.api.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RouteToHomepageMallEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouteToHomepageMallEvent:%s", this.LIZ);
    }

    public RouteToHomepageMallEvent(String mallSchema) {
        Intrinsics.checkNotNullParameter(mallSchema, "mallSchema");
        this.LIZ = mallSchema;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RouteToHomepageMallEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((RouteToHomepageMallEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
