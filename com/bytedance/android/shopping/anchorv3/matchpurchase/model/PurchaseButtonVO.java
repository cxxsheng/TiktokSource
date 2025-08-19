package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.bytedance.android.shopping.threed.repository.dto.BuyButtonComponent;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PurchaseButtonVO implements Serializable {
    public final List<BuyButtonComponent> buttonComponent;
    public final Long mpV2DiscountPrice;
    public final String mpV2DiscountTip;

    public final PurchaseButtonVO copy(List<BuyButtonComponent> list, Long l, String str) {
        return new PurchaseButtonVO(list, l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseButtonVO)) {
            return false;
        }
        PurchaseButtonVO purchaseButtonVO = (PurchaseButtonVO) obj;
        return Intrinsics.areEqual(this.buttonComponent, purchaseButtonVO.buttonComponent) && Intrinsics.areEqual(this.mpV2DiscountPrice, purchaseButtonVO.mpV2DiscountPrice) && Intrinsics.areEqual(this.mpV2DiscountTip, purchaseButtonVO.mpV2DiscountTip);
    }

    public int hashCode() {
        List<BuyButtonComponent> list = this.buttonComponent;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.mpV2DiscountPrice;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.mpV2DiscountTip;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PurchaseButtonVO(buttonComponent=");
        sb.append(this.buttonComponent);
        sb.append(", mpV2DiscountPrice=");
        sb.append(this.mpV2DiscountPrice);
        sb.append(", mpV2DiscountTip=");
        sb.append(this.mpV2DiscountTip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BuyButtonComponent> getButtonComponent() {
        return this.buttonComponent;
    }

    public final Long getMpV2DiscountPrice() {
        return this.mpV2DiscountPrice;
    }

    public final String getMpV2DiscountTip() {
        return this.mpV2DiscountTip;
    }

    public PurchaseButtonVO() {
        this(null, null, null);
    }

    public PurchaseButtonVO(List<BuyButtonComponent> list, Long l, String str) {
        this.buttonComponent = list;
        this.mpV2DiscountPrice = l;
        this.mpV2DiscountTip = str;
    }
}
