package com.bytedance.android.shopping.ligo.container.event;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AddCartProductInfoData implements Serializable {

    @SerializedName("product_price")
    public final String price;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final AddCartProductInfoData copy(String str, String str2, String str3) {
        return new AddCartProductInfoData(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddCartProductInfoData)) {
            return false;
        }
        AddCartProductInfoData addCartProductInfoData = (AddCartProductInfoData) obj;
        return Intrinsics.areEqual(this.productId, addCartProductInfoData.productId) && Intrinsics.areEqual(this.title, addCartProductInfoData.title) && Intrinsics.areEqual(this.price, addCartProductInfoData.price);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.price;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddCartProductInfoData(productId=");
        sb.append(this.productId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getTitle() {
        return this.title;
    }

    public AddCartProductInfoData(String str, String str2, String str3) {
        this.productId = str;
        this.title = str2;
        this.price = str3;
    }
}
