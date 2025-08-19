package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PromotionInfo implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("amount")
    public final long amount;

    @SerializedName("currency")
    public final String currency;

    @SerializedName("order_no")
    public final String orderNo;

    public final Object[] LIZ() {
        return new Object[]{this.orderNo, this.activityId, Long.valueOf(this.amount), this.currency};
    }

    public final PromotionInfo copy(String orderNo, String activityId, long j, String currency) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new PromotionInfo(orderNo, activityId, j, currency);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionInfo) {
            return CheckNpe.checkEqual(((PromotionInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PromotionInfo:%s,%s,%s,%s", LIZ());
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public PromotionInfo() {
        this("", "", 0L, "");
    }

    public PromotionInfo(String orderNo, String activityId, long j, String currency) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.orderNo = orderNo;
        this.activityId = activityId;
        this.amount = j;
        this.currency = currency;
    }
}
