package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class Price implements Serializable {

    @SerializedName("line_price")
    public final long linePrice;

    @SerializedName("price_type")
    public final int priceType;

    @SerializedName("show_price")
    public final long showPrice;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.showPrice), Long.valueOf(this.linePrice), Integer.valueOf(this.priceType)};
    }

    public final Price copy(long j, long j2, int i) {
        return new Price(j, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Price) {
            return CheckNpe.checkEqual(((Price) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Price:%s,%s,%s", getObjects());
    }

    public final long getLinePrice() {
        return this.linePrice;
    }

    public final int getPriceType() {
        return this.priceType;
    }

    public final long getShowPrice() {
        return this.showPrice;
    }

    public Price() {
        this(0L, 0L, 0);
    }

    public Price(long j, long j2, int i) {
        this.showPrice = j;
        this.linePrice = j2;
        this.priceType = i;
    }
}
