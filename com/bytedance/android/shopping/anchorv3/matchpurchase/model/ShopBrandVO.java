package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ShopBrandVO implements Serializable {
    public final ECUrlModel arrowIcon;
    public final String jumpHint;
    public final String schema;
    public final ECUrlModel shopIcon;
    public final String shopName;

    public final ShopBrandVO copy(ECUrlModel eCUrlModel, String str, ECUrlModel eCUrlModel2, String str2, String str3) {
        return new ShopBrandVO(eCUrlModel, str, eCUrlModel2, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopBrandVO)) {
            return false;
        }
        ShopBrandVO shopBrandVO = (ShopBrandVO) obj;
        return Intrinsics.areEqual(this.shopIcon, shopBrandVO.shopIcon) && Intrinsics.areEqual(this.shopName, shopBrandVO.shopName) && Intrinsics.areEqual(this.arrowIcon, shopBrandVO.arrowIcon) && Intrinsics.areEqual(this.jumpHint, shopBrandVO.jumpHint) && Intrinsics.areEqual(this.schema, shopBrandVO.schema);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.shopIcon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.shopName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.arrowIcon;
        int iHashCode3 = (iHashCode2 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str2 = this.jumpHint;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopBrandVO(shopIcon=");
        sb.append(this.shopIcon);
        sb.append(", shopName=");
        sb.append(this.shopName);
        sb.append(", arrowIcon=");
        sb.append(this.arrowIcon);
        sb.append(", jumpHint=");
        sb.append(this.jumpHint);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getArrowIcon() {
        return this.arrowIcon;
    }

    public final String getJumpHint() {
        return this.jumpHint;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final ECUrlModel getShopIcon() {
        return this.shopIcon;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public ShopBrandVO(ECUrlModel eCUrlModel, String str, ECUrlModel eCUrlModel2, String str2, String str3) {
        this.shopIcon = eCUrlModel;
        this.shopName = str;
        this.arrowIcon = eCUrlModel2;
        this.jumpHint = str2;
        this.schema = str3;
    }
}
