package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketPaymentInfo implements Serializable {

    @SerializedName("count")
    public final int count;

    @SerializedName("order_no")
    public final String orderNumber;

    @SerializedName("payment_url")
    public final String paymentUrl;

    @SerializedName("redpacket_no")
    public final String redPacketNumber;

    @SerializedName("redpacket_type")
    public final int redPacketType;

    @SerializedName("single_amount")
    public final long singleAmount;

    @SerializedName("status_desc")
    public final String statusDesc;

    @SerializedName("amount")
    public final long totalAmount;

    @SerializedName("pay_url_type")
    public final String urlType;

    public final RedPacketPaymentInfo copy(long j, long j2, int i, int i2, String str, String str2, String str3, String str4, String str5) {
        return new RedPacketPaymentInfo(j, j2, i, i2, str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketPaymentInfo)) {
            return false;
        }
        RedPacketPaymentInfo redPacketPaymentInfo = (RedPacketPaymentInfo) obj;
        return this.totalAmount == redPacketPaymentInfo.totalAmount && this.singleAmount == redPacketPaymentInfo.singleAmount && this.count == redPacketPaymentInfo.count && this.redPacketType == redPacketPaymentInfo.redPacketType && Intrinsics.areEqual(this.statusDesc, redPacketPaymentInfo.statusDesc) && Intrinsics.areEqual(this.paymentUrl, redPacketPaymentInfo.paymentUrl) && Intrinsics.areEqual(this.orderNumber, redPacketPaymentInfo.orderNumber) && Intrinsics.areEqual(this.redPacketNumber, redPacketPaymentInfo.redPacketNumber) && Intrinsics.areEqual(this.urlType, redPacketPaymentInfo.urlType);
    }

    public int hashCode() {
        long j = this.totalAmount;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.singleAmount;
        int i2 = (((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.count) * 31) + this.redPacketType) * 31;
        String str = this.statusDesc;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.paymentUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.redPacketNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.urlType;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPaymentInfo(totalAmount=");
        sb.append(this.totalAmount);
        sb.append(", singleAmount=");
        sb.append(this.singleAmount);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", redPacketType=");
        sb.append(this.redPacketType);
        sb.append(", statusDesc=");
        sb.append(this.statusDesc);
        sb.append(", paymentUrl=");
        sb.append(this.paymentUrl);
        sb.append(", orderNumber=");
        sb.append(this.orderNumber);
        sb.append(", redPacketNumber=");
        sb.append(this.redPacketNumber);
        sb.append(", urlType=");
        sb.append(this.urlType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final String getPaymentUrl() {
        return this.paymentUrl;
    }

    public final String getRedPacketNumber() {
        return this.redPacketNumber;
    }

    public final int getRedPacketType() {
        return this.redPacketType;
    }

    public final long getSingleAmount() {
        return this.singleAmount;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final long getTotalAmount() {
        return this.totalAmount;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public RedPacketPaymentInfo() {
        this(0L, 0L, 0, -1, null, null, null, null, null);
    }

    public final String toDebugString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPaymentInfo{totalAmount=");
        sb.append(this.totalAmount);
        sb.append(", singleAmount=");
        sb.append(this.singleAmount);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", redPacketType=");
        sb.append(this.redPacketType);
        sb.append(", statusDesc=");
        sb.append(this.statusDesc);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RedPacketPaymentInfo(long j, long j2, int i, int i2, String str, String str2, String str3, String str4, String str5) {
        this.totalAmount = j;
        this.singleAmount = j2;
        this.count = i;
        this.redPacketType = i2;
        this.statusDesc = str;
        this.paymentUrl = str2;
        this.orderNumber = str3;
        this.redPacketNumber = str4;
        this.urlType = str5;
    }
}
