package com.bytedance.android.shopping.anchorv3.repository.dto;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionAutoApplyCouponRequestParam implements Serializable {
    public final String authorId;
    public final String channelId;
    public final Integer channelType;
    public final String marketChannel;
    public final long price;
    public final String productId;
    public final String secAuthorId;
    public final String shopId;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getMarketChannel() {
        return this.marketChannel;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public PromotionAutoApplyCouponRequestParam(String productId, String shopId, long j, String marketChannel, String authorId, String secAuthorId, String str, Integer num) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(marketChannel, "marketChannel");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.productId = productId;
        this.shopId = shopId;
        this.price = j;
        this.marketChannel = marketChannel;
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        this.channelId = str;
        this.channelType = num;
    }
}
