package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommerceToutiaoButton implements Serializable {

    @SerializedName("h5_url")
    public String h5Url;

    @SerializedName("small_app_url")
    public String smallAppUrl;

    @SerializedName("text")
    public List<String> textList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("order_status")
    public int orderStatus = OrderStatus.UN_BUY.getStatus();

    @SerializedName("sku_confirm_text")
    public List<String> skuConfirmText = CollectionsKt__CollectionsKt.emptyList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OrderStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OrderStatus[] $VALUES;
        public static final OrderStatus CAN_EXPERIENCE;
        public static final OrderStatus CAN_NOT_EXPERIENCE;
        public static final OrderStatus UN_BUY;
        public static final OrderStatus UN_PAY;
        public final int status;

        public static EnumEntries<OrderStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static OrderStatus[] values() {
            return (OrderStatus[]) $VALUES.clone();
        }

        static {
            OrderStatus orderStatus = new OrderStatus("UN_BUY", 0, 1);
            UN_BUY = orderStatus;
            OrderStatus orderStatus2 = new OrderStatus("UN_PAY", 1, 2);
            UN_PAY = orderStatus2;
            OrderStatus orderStatus3 = new OrderStatus("CAN_EXPERIENCE", 2, 3);
            CAN_EXPERIENCE = orderStatus3;
            OrderStatus orderStatus4 = new OrderStatus("CAN_NOT_EXPERIENCE", 3, 4);
            CAN_NOT_EXPERIENCE = orderStatus4;
            OrderStatus[] orderStatusArr = {orderStatus, orderStatus2, orderStatus3, orderStatus4};
            $VALUES = orderStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(orderStatusArr);
        }

        public static OrderStatus valueOf(String str) {
            return (OrderStatus) Enum.valueOf(OrderStatus.class, str);
        }

        public OrderStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }

    public final String getH5Url() {
        return this.h5Url;
    }

    public final int getOrderStatus() {
        return this.orderStatus;
    }

    public final List<String> getSkuConfirmText() {
        return this.skuConfirmText;
    }

    public final String getSmallAppUrl() {
        return this.smallAppUrl;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final void setH5Url(String str) {
        this.h5Url = str;
    }

    public final void setOrderStatus(int i) {
        this.orderStatus = i;
    }

    public final void setSmallAppUrl(String str) {
        this.smallAppUrl = str;
    }

    public final void setSkuConfirmText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.skuConfirmText = list;
    }

    public final void setTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textList = list;
    }
}
