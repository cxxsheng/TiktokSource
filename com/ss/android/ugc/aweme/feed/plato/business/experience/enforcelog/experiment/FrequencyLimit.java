package com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class FrequencyLimit {
    public final int checkScope;
    public final int effectiveEndTime;
    public final int effectiveStartTime;
    public final int effectiveVV;
    public final boolean enable;
    public final int waitItem;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.checkScope), Integer.valueOf(this.waitItem), Integer.valueOf(this.effectiveVV), Integer.valueOf(this.effectiveStartTime), Integer.valueOf(this.effectiveEndTime)};
    }

    public final FrequencyLimit copy(boolean z, int i, int i2, int i3, int i4, int i5) {
        return new FrequencyLimit(z, i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrequencyLimit) {
            return CheckNpe.checkEqual(((FrequencyLimit) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrequencyLimit:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCheckScope() {
        return this.checkScope;
    }

    public final int getEffectiveEndTime() {
        return this.effectiveEndTime;
    }

    public final int getEffectiveStartTime() {
        return this.effectiveStartTime;
    }

    public final int getEffectiveVV() {
        return this.effectiveVV;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getWaitItem() {
        return this.waitItem;
    }

    public FrequencyLimit(boolean z, int i, int i2, int i3, int i4, int i5) {
        this.enable = z;
        this.checkScope = i;
        this.waitItem = i2;
        this.effectiveVV = i3;
        this.effectiveStartTime = i4;
        this.effectiveEndTime = i5;
    }
}
