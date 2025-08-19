package com.ss.android.ugc.aweme.feed.model.coupon;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class CNYBalance implements Serializable {

    @SerializedName("balance")
    public final int balance;

    @SerializedName("total")
    public final long total;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.balance), Long.valueOf(this.total)};
    }

    public final CNYBalance copy(int i, long j) {
        return new CNYBalance(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CNYBalance) {
            return CheckNpe.checkEqual(((CNYBalance) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CNYBalance:%s,%s", LIZ());
    }

    public final int getBalance() {
        return this.balance;
    }

    public final long getTotal() {
        return this.total;
    }

    public CNYBalance() {
        this(0, 0L);
    }

    public CNYBalance(int i, long j) {
        this.balance = i;
        this.total = j;
    }
}
