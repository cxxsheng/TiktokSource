package com.bytedance.android.shopping.ligo.container.event;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveLigoCartStatusChangeEventData implements Serializable {

    @SerializedName("cart_extra")
    public final AddCartExtraData cartExtra;

    @SerializedName("event_from")
    public final String eventFrom;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("sku_num")
    public final Integer skuNum;

    @SerializedName("status")
    public final int status;

    public final LiveLigoCartStatusChangeEventData copy(int i, String str, String str2, Integer num, String eventFrom, AddCartExtraData addCartExtraData) {
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        return new LiveLigoCartStatusChangeEventData(i, str, str2, num, eventFrom, addCartExtraData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveLigoCartStatusChangeEventData)) {
            return false;
        }
        LiveLigoCartStatusChangeEventData liveLigoCartStatusChangeEventData = (LiveLigoCartStatusChangeEventData) obj;
        return this.status == liveLigoCartStatusChangeEventData.status && Intrinsics.areEqual(this.productId, liveLigoCartStatusChangeEventData.productId) && Intrinsics.areEqual(this.skuId, liveLigoCartStatusChangeEventData.skuId) && Intrinsics.areEqual(this.skuNum, liveLigoCartStatusChangeEventData.skuNum) && Intrinsics.areEqual(this.eventFrom, liveLigoCartStatusChangeEventData.eventFrom) && Intrinsics.areEqual(this.cartExtra, liveLigoCartStatusChangeEventData.cartExtra);
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.productId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.skuId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.skuNum;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.eventFrom.hashCode()) * 31;
        AddCartExtraData addCartExtraData = this.cartExtra;
        return iHashCode3 + (addCartExtraData != null ? addCartExtraData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLigoCartStatusChangeEventData(status=");
        sb.append(this.status);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", skuId=");
        sb.append(this.skuId);
        sb.append(", skuNum=");
        sb.append(this.skuNum);
        sb.append(", eventFrom=");
        sb.append(this.eventFrom);
        sb.append(", cartExtra=");
        sb.append(this.cartExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AddCartExtraData getCartExtra() {
        return this.cartExtra;
    }

    public final String getEventFrom() {
        return this.eventFrom;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final Integer getSkuNum() {
        return this.skuNum;
    }

    public final int getStatus() {
        return this.status;
    }

    public LiveLigoCartStatusChangeEventData(int i, String str, String str2, Integer num, String eventFrom, AddCartExtraData addCartExtraData) {
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        this.status = i;
        this.productId = str;
        this.skuId = str2;
        this.skuNum = num;
        this.eventFrom = eventFrom;
        this.cartExtra = addCartExtraData;
    }
}
