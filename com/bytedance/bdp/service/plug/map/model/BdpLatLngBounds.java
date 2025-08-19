package com.bytedance.bdp.service.plug.map.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpLatLngBounds {
    public final BdpLatLng northEast;
    public final BdpLatLng southWest;

    private Object[] getObjects() {
        return new Object[]{this.southWest, this.northEast};
    }

    public final BdpLatLngBounds copy(BdpLatLng southWest, BdpLatLng northEast) {
        Intrinsics.checkNotNullParameter(southWest, "southWest");
        Intrinsics.checkNotNullParameter(northEast, "northEast");
        return new BdpLatLngBounds(southWest, northEast);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpLatLngBounds) {
            return CheckNpe.checkEqual(((BdpLatLngBounds) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpLatLngBounds:%s,%s", getObjects());
    }

    public final BdpLatLng getNorthEast() {
        return this.northEast;
    }

    public final BdpLatLng getSouthWest() {
        return this.southWest;
    }

    public BdpLatLngBounds(BdpLatLng southWest, BdpLatLng northEast) {
        Intrinsics.checkNotNullParameter(southWest, "southWest");
        Intrinsics.checkNotNullParameter(northEast, "northEast");
        this.southWest = southWest;
        this.northEast = northEast;
    }
}
