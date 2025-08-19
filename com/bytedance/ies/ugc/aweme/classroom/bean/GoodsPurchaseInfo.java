package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GoodsPurchaseInfo implements Serializable {

    @SerializedName("price")
    public final Price price;

    @SerializedName("purchase_status")
    public final boolean purchaseStatus;

    public final GoodsPurchaseInfo copy(boolean z, Price price) {
        return new GoodsPurchaseInfo(z, price);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodsPurchaseInfo)) {
            return false;
        }
        GoodsPurchaseInfo goodsPurchaseInfo = (GoodsPurchaseInfo) obj;
        return this.purchaseStatus == goodsPurchaseInfo.purchaseStatus && Intrinsics.areEqual(this.price, goodsPurchaseInfo.price);
    }

    public int hashCode() {
        int i = (this.purchaseStatus ? 1231 : 1237) * 31;
        Price price = this.price;
        return i + (price == null ? 0 : price.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsPurchaseInfo(purchaseStatus=");
        sb.append(this.purchaseStatus);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Price getPrice() {
        return this.price;
    }

    public final boolean getPurchaseStatus() {
        return this.purchaseStatus;
    }

    public GoodsPurchaseInfo() {
        this(false, null);
    }

    public GoodsPurchaseInfo(boolean z, Price price) {
        this.purchaseStatus = z;
        this.price = price;
    }
}
