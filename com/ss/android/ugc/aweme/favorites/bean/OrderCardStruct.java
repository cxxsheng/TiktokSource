package com.ss.android.ugc.aweme.favorites.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class OrderCardStruct {

    @SerializedName(Constants.APP_ID)
    public final String appId;

    @SerializedName("biz_line")
    public final Integer bizline;

    @SerializedName("expire_time_text")
    public final String expireTimeText;

    @SerializedName("is_life_order")
    public final boolean isLifeOrder;

    @SerializedName("order_id")
    public final String orderId;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("pay_amount")
    public final long payAmount;

    @SerializedName("spu_list")
    public final List<OrderSpuStruct> spuList;

    public final OrderCardStruct copy(List<OrderSpuStruct> list, long j, String str, String str2, String str3, Integer num, boolean z, String str4) {
        return new OrderCardStruct(list, j, str, str2, str3, num, z, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderCardStruct)) {
            return false;
        }
        OrderCardStruct orderCardStruct = (OrderCardStruct) obj;
        return Intrinsics.areEqual(this.spuList, orderCardStruct.spuList) && this.payAmount == orderCardStruct.payAmount && Intrinsics.areEqual(this.orderUrl, orderCardStruct.orderUrl) && Intrinsics.areEqual(this.orderId, orderCardStruct.orderId) && Intrinsics.areEqual(this.appId, orderCardStruct.appId) && Intrinsics.areEqual(this.bizline, orderCardStruct.bizline) && this.isLifeOrder == orderCardStruct.isLifeOrder && Intrinsics.areEqual(this.expireTimeText, orderCardStruct.expireTimeText);
    }

    public int hashCode() {
        List<OrderSpuStruct> list = this.spuList;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.payAmount;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.orderUrl;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.bizline;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + (this.isLifeOrder ? 1231 : 1237)) * 31;
        String str4 = this.expireTimeText;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderCardStruct(spuList=");
        sb.append(this.spuList);
        sb.append(", payAmount=");
        sb.append(this.payAmount);
        sb.append(", orderUrl=");
        sb.append(this.orderUrl);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", bizline=");
        sb.append(this.bizline);
        sb.append(", isLifeOrder=");
        sb.append(this.isLifeOrder);
        sb.append(", expireTimeText=");
        sb.append(this.expireTimeText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Integer getBizline() {
        return this.bizline;
    }

    public final String getExpireTimeText() {
        return this.expireTimeText;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final long getPayAmount() {
        return this.payAmount;
    }

    public final List<OrderSpuStruct> getSpuList() {
        return this.spuList;
    }

    public final boolean isLifeOrder() {
        return this.isLifeOrder;
    }

    public OrderCardStruct() {
        this(null, 0L, null, null, null, null, true, null);
    }

    public OrderCardStruct(List<OrderSpuStruct> list, long j, String str, String str2, String str3, Integer num, boolean z, String str4) {
        this.spuList = list;
        this.payAmount = j;
        this.orderUrl = str;
        this.orderId = str2;
        this.appId = str3;
        this.bizline = num;
        this.isLifeOrder = z;
        this.expireTimeText = str4;
    }
}
