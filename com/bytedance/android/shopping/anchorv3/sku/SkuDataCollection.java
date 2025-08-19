package com.bytedance.android.shopping.anchorv3.sku;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuDataCollection implements Serializable {
    public final Integer actionType;
    public final boolean addShopCart;
    public final int applyCoupon;
    public final ECUrlModel defaultImage;
    public final String deliveryDelayDes;
    public final PromotionDepositPresaleActivity depositPresaleActivity;
    public final String h5Url;
    public final boolean isGroupingBuy;
    public final boolean isInSecKill;
    public final boolean isSecKillActivity;
    public final boolean isVirtual;
    public final String kolUserTags;
    public final String logData;
    public final String preSellDelayDes;
    public final int preSellType;
    public final long promotionSource;
    public final boolean showInstallmentFlag;
    public final boolean showLimitNumber;

    public final SkuDataCollection copy(long j, String str, boolean z, ECUrlModel eCUrlModel, boolean z2, boolean z3, Integer num, int i, int i2, String str2, String str3, boolean z4, boolean z5, String str4, boolean z6, String str5, boolean z7, PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        return new SkuDataCollection(j, str, z, eCUrlModel, z2, z3, num, i, i2, str2, str3, z4, z5, str4, z6, str5, z7, promotionDepositPresaleActivity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuDataCollection)) {
            return false;
        }
        SkuDataCollection skuDataCollection = (SkuDataCollection) obj;
        return this.promotionSource == skuDataCollection.promotionSource && Intrinsics.areEqual(this.h5Url, skuDataCollection.h5Url) && this.isVirtual == skuDataCollection.isVirtual && Intrinsics.areEqual(this.defaultImage, skuDataCollection.defaultImage) && this.showLimitNumber == skuDataCollection.showLimitNumber && this.addShopCart == skuDataCollection.addShopCart && Intrinsics.areEqual(this.actionType, skuDataCollection.actionType) && this.applyCoupon == skuDataCollection.applyCoupon && this.preSellType == skuDataCollection.preSellType && Intrinsics.areEqual(this.preSellDelayDes, skuDataCollection.preSellDelayDes) && Intrinsics.areEqual(this.deliveryDelayDes, skuDataCollection.deliveryDelayDes) && this.isSecKillActivity == skuDataCollection.isSecKillActivity && this.isInSecKill == skuDataCollection.isInSecKill && Intrinsics.areEqual(this.kolUserTags, skuDataCollection.kolUserTags) && this.isGroupingBuy == skuDataCollection.isGroupingBuy && Intrinsics.areEqual(this.logData, skuDataCollection.logData) && this.showInstallmentFlag == skuDataCollection.showInstallmentFlag && Intrinsics.areEqual(this.depositPresaleActivity, skuDataCollection.depositPresaleActivity);
    }

    public int hashCode() {
        long j = this.promotionSource;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.h5Url;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isVirtual ? 1231 : 1237)) * 31;
        ECUrlModel eCUrlModel = this.defaultImage;
        int iHashCode2 = (((((iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + (this.showLimitNumber ? 1231 : 1237)) * 31) + (this.addShopCart ? 1231 : 1237)) * 31;
        Integer num = this.actionType;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.applyCoupon) * 31) + this.preSellType) * 31;
        String str2 = this.preSellDelayDes;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryDelayDes;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isSecKillActivity ? 1231 : 1237)) * 31) + (this.isInSecKill ? 1231 : 1237)) * 31;
        String str4 = this.kolUserTags;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isGroupingBuy ? 1231 : 1237)) * 31;
        String str5 = this.logData;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.showInstallmentFlag ? 1231 : 1237)) * 31;
        PromotionDepositPresaleActivity promotionDepositPresaleActivity = this.depositPresaleActivity;
        return iHashCode7 + (promotionDepositPresaleActivity != null ? promotionDepositPresaleActivity.hashCode() : 0);
    }

    public String toString() {
        return "SkuDataCollection(promotionSource=" + this.promotionSource + ", h5Url=" + this.h5Url + ", isVirtual=" + this.isVirtual + ", defaultImage=" + this.defaultImage + ", showLimitNumber=" + this.showLimitNumber + ", addShopCart=" + this.addShopCart + ", actionType=" + this.actionType + ", applyCoupon=" + this.applyCoupon + ", preSellType=" + this.preSellType + ", preSellDelayDes=" + this.preSellDelayDes + ", deliveryDelayDes=" + this.deliveryDelayDes + ", isSecKillActivity=" + this.isSecKillActivity + ", isInSecKill=" + this.isInSecKill + ", kolUserTags=" + this.kolUserTags + ", isGroupingBuy=" + this.isGroupingBuy + ", logData=" + this.logData + ", showInstallmentFlag=" + this.showInstallmentFlag + ", depositPresaleActivity=" + this.depositPresaleActivity + ')';
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final boolean getAddShopCart() {
        return this.addShopCart;
    }

    public final int getApplyCoupon() {
        return this.applyCoupon;
    }

    public final ECUrlModel getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDeliveryDelayDes() {
        return this.deliveryDelayDes;
    }

    public final PromotionDepositPresaleActivity getDepositPresaleActivity() {
        return this.depositPresaleActivity;
    }

    public final String getH5Url() {
        return this.h5Url;
    }

    public final String getKolUserTags() {
        return this.kolUserTags;
    }

    public final String getLogData() {
        return this.logData;
    }

    public final String getPreSellDelayDes() {
        return this.preSellDelayDes;
    }

    public final int getPreSellType() {
        return this.preSellType;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final boolean getShowInstallmentFlag() {
        return this.showInstallmentFlag;
    }

    public final boolean getShowLimitNumber() {
        return this.showLimitNumber;
    }

    public final boolean isGroupingBuy() {
        return this.isGroupingBuy;
    }

    public final boolean isInSecKill() {
        return this.isInSecKill;
    }

    public final boolean isSecKillActivity() {
        return this.isSecKillActivity;
    }

    public final boolean isVirtual() {
        return this.isVirtual;
    }

    public SkuDataCollection() {
        this(0L, null, false, null, false, false, null, 0, 0, null, null, false, false, null, false, null, false, null);
    }

    public SkuDataCollection(long j, String str, boolean z, ECUrlModel eCUrlModel, boolean z2, boolean z3, Integer num, int i, int i2, String str2, String str3, boolean z4, boolean z5, String str4, boolean z6, String str5, boolean z7, PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        this.promotionSource = j;
        this.h5Url = str;
        this.isVirtual = z;
        this.defaultImage = eCUrlModel;
        this.showLimitNumber = z2;
        this.addShopCart = z3;
        this.actionType = num;
        this.applyCoupon = i;
        this.preSellType = i2;
        this.preSellDelayDes = str2;
        this.deliveryDelayDes = str3;
        this.isSecKillActivity = z4;
        this.isInSecKill = z5;
        this.kolUserTags = str4;
        this.isGroupingBuy = z6;
        this.logData = str5;
        this.showInstallmentFlag = z7;
        this.depositPresaleActivity = promotionDepositPresaleActivity;
    }
}
