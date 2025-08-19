package com.bytedane.aweme.map.api.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RouteData {
    public final int duration;
    public final RoutePlan routePlan;

    private Object[] getObjects() {
        return new Object[]{this.routePlan, Integer.valueOf(this.duration)};
    }

    public final RouteData copy(RoutePlan routePlan, int i) {
        Intrinsics.checkNotNullParameter(routePlan, "routePlan");
        return new RouteData(routePlan, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RouteData) {
            return CheckNpe.checkEqual(((RouteData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RouteData:%s,%s", getObjects());
    }

    public final int getDuration() {
        return this.duration;
    }

    public final RoutePlan getRoutePlan() {
        return this.routePlan;
    }

    public RouteData(RoutePlan routePlan, int i) {
        Intrinsics.checkNotNullParameter(routePlan, "routePlan");
        this.routePlan = routePlan;
        this.duration = i;
    }
}
