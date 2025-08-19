package com.bytedance.android.shopping.ligo.container.event;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AddCartExtraData implements Serializable {

    @SerializedName("operation_start_time")
    public final long addCartStartTime;

    @SerializedName("cart_add_end_time")
    public final long addCartSuccessTime;

    @SerializedName("product_info")
    public final AddCartProductInfoData productInfo;

    @SerializedName("target")
    public final String target;

    public final AddCartExtraData copy(String str, long j, long j2, AddCartProductInfoData addCartProductInfoData) {
        return new AddCartExtraData(str, j, j2, addCartProductInfoData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddCartExtraData)) {
            return false;
        }
        AddCartExtraData addCartExtraData = (AddCartExtraData) obj;
        return Intrinsics.areEqual(this.target, addCartExtraData.target) && this.addCartStartTime == addCartExtraData.addCartStartTime && this.addCartSuccessTime == addCartExtraData.addCartSuccessTime && Intrinsics.areEqual(this.productInfo, addCartExtraData.productInfo);
    }

    public int hashCode() {
        String str = this.target;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.addCartStartTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.addCartSuccessTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        AddCartProductInfoData addCartProductInfoData = this.productInfo;
        return i2 + (addCartProductInfoData != null ? addCartProductInfoData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddCartExtraData(target=");
        sb.append(this.target);
        sb.append(", addCartStartTime=");
        sb.append(this.addCartStartTime);
        sb.append(", addCartSuccessTime=");
        sb.append(this.addCartSuccessTime);
        sb.append(", productInfo=");
        sb.append(this.productInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAddCartStartTime() {
        return this.addCartStartTime;
    }

    public final long getAddCartSuccessTime() {
        return this.addCartSuccessTime;
    }

    public final AddCartProductInfoData getProductInfo() {
        return this.productInfo;
    }

    public final String getTarget() {
        return this.target;
    }

    public AddCartExtraData(String str, long j, long j2, AddCartProductInfoData addCartProductInfoData) {
        this.target = str;
        this.addCartStartTime = j;
        this.addCartSuccessTime = j2;
        this.productInfo = addCartProductInfoData;
    }
}
