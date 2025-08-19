package com.bytedance.android.shopping.anchorv3.comment.model;

import com.bytedance.android.ec.model.response.LynxCellDataConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomProductCardInfo implements Serializable {

    @SerializedName("config")
    public LynxCellDataConfig lynxConfig;

    @SerializedName("product_card_info")
    public String productCardInfo;

    @SerializedName("show_product_card")
    public boolean showProductCard;

    public final BottomProductCardInfo copy(boolean z, String str, LynxCellDataConfig lynxCellDataConfig) {
        return new BottomProductCardInfo(z, str, lynxCellDataConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomProductCardInfo)) {
            return false;
        }
        BottomProductCardInfo bottomProductCardInfo = (BottomProductCardInfo) obj;
        return this.showProductCard == bottomProductCardInfo.showProductCard && Intrinsics.areEqual(this.productCardInfo, bottomProductCardInfo.productCardInfo) && Intrinsics.areEqual(this.lynxConfig, bottomProductCardInfo.lynxConfig);
    }

    public int hashCode() {
        int i = (this.showProductCard ? 1231 : 1237) * 31;
        String str = this.productCardInfo;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        LynxCellDataConfig lynxCellDataConfig = this.lynxConfig;
        return iHashCode + (lynxCellDataConfig != null ? lynxCellDataConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomProductCardInfo(showProductCard=");
        sb.append(this.showProductCard);
        sb.append(", productCardInfo=");
        sb.append(this.productCardInfo);
        sb.append(", lynxConfig=");
        sb.append(this.lynxConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LynxCellDataConfig getLynxConfig() {
        return this.lynxConfig;
    }

    public final String getProductCardInfo() {
        return this.productCardInfo;
    }

    public final boolean getShowProductCard() {
        return this.showProductCard;
    }

    public BottomProductCardInfo() {
        this(false, "", null);
    }

    public final void setLynxConfig(LynxCellDataConfig lynxCellDataConfig) {
        this.lynxConfig = lynxCellDataConfig;
    }

    public final void setProductCardInfo(String str) {
        this.productCardInfo = str;
    }

    public final void setShowProductCard(boolean z) {
        this.showProductCard = z;
    }

    public BottomProductCardInfo(boolean z, String str, LynxCellDataConfig lynxCellDataConfig) {
        this.showProductCard = z;
        this.productCardInfo = str;
        this.lynxConfig = lynxCellDataConfig;
    }
}
