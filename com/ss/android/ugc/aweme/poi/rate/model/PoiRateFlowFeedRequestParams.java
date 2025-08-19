package com.ss.android.ugc.aweme.poi.rate.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiRateFlowFeedRequestParams implements Serializable {
    public final long labelId;
    public final int labelType;
    public final String poiId;

    public final Object[] LIZ() {
        return new Object[]{this.poiId, Integer.valueOf(this.labelType), Long.valueOf(this.labelId)};
    }

    public final PoiRateFlowFeedRequestParams copy(String poiId, int i, long j) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        return new PoiRateFlowFeedRequestParams(poiId, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiRateFlowFeedRequestParams) {
            return CheckNpe.checkEqual(((PoiRateFlowFeedRequestParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiRateFlowFeedRequestParams:%s,%s,%s", LIZ());
    }

    public final long getLabelId() {
        return this.labelId;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public PoiRateFlowFeedRequestParams(String poiId, int i, long j) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        this.poiId = poiId;
        this.labelType = i;
        this.labelId = j;
    }
}
