package com.ss.android.ugc.aweme.discover.model.suggest;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class PopularRecommendShowStatus {
    public boolean hasInsertCard;
    public boolean isMaskShow;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.hasInsertCard), Boolean.valueOf(this.isMaskShow)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PopularRecommendShowStatus) {
            return CheckNpe.checkEqual(((PopularRecommendShowStatus) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopularRecommendShowStatus:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.hasInsertCard;
    }

    public final boolean LIZJ() {
        return this.isMaskShow;
    }

    public PopularRecommendShowStatus() {
        this(false, false);
    }

    public final void LIZLLL(boolean z) {
        this.hasInsertCard = z;
    }

    public final void LJ(boolean z) {
        this.isMaskShow = z;
    }

    public PopularRecommendShowStatus(boolean z, boolean z2) {
        this.hasInsertCard = z;
        this.isMaskShow = z2;
    }
}
