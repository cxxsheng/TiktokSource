package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class InsertRecommendSearchCardEvent {
    public final SearchAggregateCommodity commodity;

    public final SearchAggregateCommodity LIZ() {
        return this.commodity;
    }

    public final int hashCode() {
        return Objects.hash(this.commodity);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertRecommendSearchCardEvent:%s", this.commodity);
    }

    public InsertRecommendSearchCardEvent(SearchAggregateCommodity commodity) {
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        this.commodity = commodity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InsertRecommendSearchCardEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((InsertRecommendSearchCardEvent) obj).commodity}, new Object[]{this.commodity});
    }
}
