package com.bytedance.android.shopping.mall.homepage.card.common;

import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$Product {
    public final String accessibilityLabel;
    public final String cover;
    public final CommonData.MarketingData marketingData;
    public final CommonModel$Price price;
    public final String recReason;
    public final int sales;
    public final String title;

    public final CommonModel$Product copy(String cover, String title, CommonModel$Price price, int i, String accessibilityLabel, String recReason, CommonData.MarketingData marketingData) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        Intrinsics.checkNotNullParameter(recReason, "recReason");
        return new CommonModel$Product(cover, title, price, i, accessibilityLabel, recReason, marketingData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonModel$Product)) {
            return false;
        }
        CommonModel$Product commonModel$Product = (CommonModel$Product) obj;
        return Intrinsics.areEqual(this.cover, commonModel$Product.cover) && Intrinsics.areEqual(this.title, commonModel$Product.title) && Intrinsics.areEqual(this.price, commonModel$Product.price) && this.sales == commonModel$Product.sales && Intrinsics.areEqual(this.accessibilityLabel, commonModel$Product.accessibilityLabel) && Intrinsics.areEqual(this.recReason, commonModel$Product.recReason) && Intrinsics.areEqual(this.marketingData, commonModel$Product.marketingData);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.cover.hashCode() * 31) + this.title.hashCode()) * 31) + this.price.hashCode()) * 31) + this.sales) * 31) + this.accessibilityLabel.hashCode()) * 31) + this.recReason.hashCode()) * 31;
        CommonData.MarketingData marketingData = this.marketingData;
        return iHashCode + (marketingData == null ? 0 : marketingData.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Product(cover=");
        sb.append(this.cover);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", sales=");
        sb.append(this.sales);
        sb.append(", accessibilityLabel=");
        sb.append(this.accessibilityLabel);
        sb.append(", recReason=");
        sb.append(this.recReason);
        sb.append(", marketingData=");
        sb.append(this.marketingData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final String getCover() {
        return this.cover;
    }

    public final CommonData.MarketingData getMarketingData() {
        return this.marketingData;
    }

    public final CommonModel$Price getPrice() {
        return this.price;
    }

    public final String getRecReason() {
        return this.recReason;
    }

    public final int getSales() {
        return this.sales;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isReturnRewardContainerVisible$mall_release() {
        CommonData.MarketingData marketingData = this.marketingData;
        if (marketingData != null && marketingData.getReturnRewardPrefix() != null && this.marketingData.getReturnReward() != null && this.marketingData.getReturnRewardUnit() != null) {
            return true;
        }
        return false;
    }

    public final String getRewardText$mall_release() {
        String returnRewardPrefix;
        String returnReward;
        StringBuilder sb = StringBuilderCache.get();
        CommonData.MarketingData marketingData = this.marketingData;
        String returnRewardUnit = null;
        if (marketingData != null) {
            returnRewardPrefix = marketingData.getReturnRewardPrefix();
        } else {
            returnRewardPrefix = null;
        }
        sb.append(returnRewardPrefix);
        CommonData.MarketingData marketingData2 = this.marketingData;
        if (marketingData2 != null) {
            returnReward = marketingData2.getReturnReward();
        } else {
            returnReward = null;
        }
        sb.append(returnReward);
        CommonData.MarketingData marketingData3 = this.marketingData;
        if (marketingData3 != null) {
            returnRewardUnit = marketingData3.getReturnRewardUnit();
        }
        sb.append(returnRewardUnit);
        return StringBuilderCache.release(sb);
    }

    public CommonModel$Product(String cover, String title, CommonModel$Price price, int i, String accessibilityLabel, String recReason, CommonData.MarketingData marketingData) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        Intrinsics.checkNotNullParameter(recReason, "recReason");
        this.cover = cover;
        this.title = title;
        this.price = price;
        this.sales = i;
        this.accessibilityLabel = accessibilityLabel;
        this.recReason = recReason;
        this.marketingData = marketingData;
    }
}
