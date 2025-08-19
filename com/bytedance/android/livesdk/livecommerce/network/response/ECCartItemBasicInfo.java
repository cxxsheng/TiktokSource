package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECCartItemBasicInfo implements Serializable {

    @SerializedName("cart_id")
    public final String cartId;

    @SerializedName("combo_id")
    public final String comboId;

    @SerializedName("combo_num")
    public final int comboNum;

    @SerializedName("is_multi_sku")
    public final Boolean isMultiSku;

    @SerializedName("name")
    public final String name;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("shop_id")
    public final String shopId;

    @SerializedName("spec_desc")
    public final String specDesc;

    @SerializedName("spec_pic")
    public final String specPic;

    public final ECCartItemBasicInfo copy(String str, String str2, String str3, String str4, String str5, String str6, int i, Boolean bool, String str7) {
        return new ECCartItemBasicInfo(str, str2, str3, str4, str5, str6, i, bool, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCartItemBasicInfo)) {
            return false;
        }
        ECCartItemBasicInfo eCCartItemBasicInfo = (ECCartItemBasicInfo) obj;
        return Intrinsics.areEqual(this.cartId, eCCartItemBasicInfo.cartId) && Intrinsics.areEqual(this.productId, eCCartItemBasicInfo.productId) && Intrinsics.areEqual(this.name, eCCartItemBasicInfo.name) && Intrinsics.areEqual(this.specPic, eCCartItemBasicInfo.specPic) && Intrinsics.areEqual(this.specDesc, eCCartItemBasicInfo.specDesc) && Intrinsics.areEqual(this.comboId, eCCartItemBasicInfo.comboId) && this.comboNum == eCCartItemBasicInfo.comboNum && Intrinsics.areEqual(this.isMultiSku, eCCartItemBasicInfo.isMultiSku) && Intrinsics.areEqual(this.shopId, eCCartItemBasicInfo.shopId);
    }

    public int hashCode() {
        String str = this.cartId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.specPic;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.specDesc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.comboId;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.comboNum) * 31;
        Boolean bool = this.isMultiSku;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.shopId;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCartItemBasicInfo(cartId=");
        sb.append(this.cartId);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", specPic=");
        sb.append(this.specPic);
        sb.append(", specDesc=");
        sb.append(this.specDesc);
        sb.append(", comboId=");
        sb.append(this.comboId);
        sb.append(", comboNum=");
        sb.append(this.comboNum);
        sb.append(", isMultiSku=");
        sb.append(this.isMultiSku);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCartId() {
        return this.cartId;
    }

    public final String getComboId() {
        return this.comboId;
    }

    public final int getComboNum() {
        return this.comboNum;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getSpecDesc() {
        return this.specDesc;
    }

    public final String getSpecPic() {
        return this.specPic;
    }

    public final Boolean isMultiSku() {
        return this.isMultiSku;
    }

    public ECCartItemBasicInfo() {
        this(null, null, null, null, null, null, 0, null, null);
    }

    public ECCartItemBasicInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, Boolean bool, String str7) {
        this.cartId = str;
        this.productId = str2;
        this.name = str3;
        this.specPic = str4;
        this.specDesc = str5;
        this.comboId = str6;
        this.comboNum = i;
        this.isMultiSku = bool;
        this.shopId = str7;
    }
}
