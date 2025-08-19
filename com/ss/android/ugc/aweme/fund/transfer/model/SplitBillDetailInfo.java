package com.ss.android.ugc.aweme.fund.transfer.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class SplitBillDetailInfo implements Serializable {

    @SerializedName("pay_count")
    public final long payCount;

    @SerializedName("total_amount")
    public final long totalAmount;

    @SerializedName("un_pay_count")
    public final long unPayCount;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.totalAmount), Long.valueOf(this.payCount), Long.valueOf(this.unPayCount)};
    }

    public final SplitBillDetailInfo copy(long j, long j2, long j3) {
        return new SplitBillDetailInfo(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SplitBillDetailInfo) {
            return CheckNpe.checkEqual(((SplitBillDetailInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SplitBillDetailInfo:%s,%s,%s", LIZ());
    }

    public final long getPayCount() {
        return this.payCount;
    }

    public final long getTotalAmount() {
        return this.totalAmount;
    }

    public final long getUnPayCount() {
        return this.unPayCount;
    }

    public SplitBillDetailInfo() {
        this(0L, 0L, 0L);
    }

    public SplitBillDetailInfo(long j, long j2, long j3) {
        this.totalAmount = j;
        this.payCount = j2;
        this.unPayCount = j3;
    }
}
