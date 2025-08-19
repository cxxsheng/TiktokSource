package com.ss.android.ugc.aweme.trade.goods.collectguide;

import X.C20827116Ve;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes38.dex */
public final class SortRuleGuide {
    public static final C20827116Ve Companion = new Object() { // from class: X.16Ve
    };

    @SerializedName("cross_poi")
    public final int crossPoi;

    @SerializedName("record_close")
    public final int recordClose;

    @SerializedName("x_day")
    public final int xDay;

    @SerializedName("y_time")
    public final int yTime;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.crossPoi), Integer.valueOf(this.xDay), Integer.valueOf(this.yTime), Integer.valueOf(this.recordClose)};
    }

    public final SortRuleGuide copy(int i, int i2, int i3, int i4) {
        return new SortRuleGuide(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SortRuleGuide) {
            return CheckNpe.checkEqual(((SortRuleGuide) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SortRuleGuide:%s,%s,%s,%s", getObjects());
    }

    public final int getCrossPoi() {
        return this.crossPoi;
    }

    public final int getRecordClose() {
        return this.recordClose;
    }

    public final int getXDay() {
        return this.xDay;
    }

    public final int getYTime() {
        return this.yTime;
    }

    public SortRuleGuide() {
        this(0, 0, 0, 0);
    }

    public SortRuleGuide(int i, int i2, int i3, int i4) {
        this.crossPoi = i;
        this.xDay = i2;
        this.yTime = i3;
        this.recordClose = i4;
    }
}
