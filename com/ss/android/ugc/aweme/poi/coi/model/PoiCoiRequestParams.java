package com.ss.android.ugc.aweme.poi.coi.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PoiCoiRequestParams implements Serializable {
    public final String itemId;
    public final String poiId;

    public final Object[] LIZ() {
        return new Object[]{this.poiId, this.itemId};
    }

    public final PoiCoiRequestParams copy(String poiId, String itemId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new PoiCoiRequestParams(poiId, itemId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiCoiRequestParams) {
            return CheckNpe.checkEqual(((PoiCoiRequestParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiCoiRequestParams:%s,%s", LIZ());
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public PoiCoiRequestParams(String poiId, String itemId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.poiId = poiId;
        this.itemId = itemId;
    }
}
