package com.bytedance.android.shopping.mall.homepage.card.common;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$Price {
    public final String above;
    public final String decimals;
    public final String integers;
    public final String kind;
    public final String label;
    public final String unit;

    private Object[] getObjects() {
        return new Object[]{this.kind, this.integers, this.decimals, this.unit, this.above, this.label};
    }

    public final CommonModel$Price copy(String kind, String integers, String decimals, String unit, String above, String label) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(integers, "integers");
        Intrinsics.checkNotNullParameter(decimals, "decimals");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(above, "above");
        Intrinsics.checkNotNullParameter(label, "label");
        return new CommonModel$Price(kind, integers, decimals, unit, above, label);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonModel$Price) {
            return CheckNpe.checkEqual(((CommonModel$Price) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonModel$Price:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAbove() {
        return this.above;
    }

    public final String getDecimals() {
        return this.decimals;
    }

    public final String getIntegers() {
        return this.integers;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getUnit() {
        return this.unit;
    }

    public CommonModel$Price(String kind, String integers, String decimals, String unit, String above, String label) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(integers, "integers");
        Intrinsics.checkNotNullParameter(decimals, "decimals");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(above, "above");
        Intrinsics.checkNotNullParameter(label, "label");
        this.kind = kind;
        this.integers = integers;
        this.decimals = decimals;
        this.unit = unit;
        this.above = above;
        this.label = label;
    }
}
