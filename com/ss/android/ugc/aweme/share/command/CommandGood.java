package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommandGood implements Serializable {

    @SerializedName("base_min_price")
    public final long baseMinPrice;

    @SerializedName("base_price_prefix")
    public final String basePricePrefix;

    @SerializedName("discount_min_price")
    public final long discountMinPrice;

    @SerializedName("discount_price_prefix")
    public final String discountPricePrefix;

    @SerializedName("img")
    public final UrlModel img;

    @SerializedName("marking_price")
    public final long markingPrice;

    @SerializedName("max_price")
    public final long maxPrice;

    @SerializedName("min_price")
    public final long minPrice;

    @SerializedName("sales")
    public final int sales;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final CommandGood copy(String str, int i, UrlModel urlModel, long j, long j2, long j3, long j4, long j5, String basePricePrefix, String discountPricePrefix) {
        Intrinsics.checkNotNullParameter(basePricePrefix, "basePricePrefix");
        Intrinsics.checkNotNullParameter(discountPricePrefix, "discountPricePrefix");
        return new CommandGood(str, i, urlModel, j, j2, j3, j4, j5, basePricePrefix, discountPricePrefix);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandGood)) {
            return false;
        }
        CommandGood commandGood = (CommandGood) obj;
        return Intrinsics.areEqual(this.title, commandGood.title) && this.sales == commandGood.sales && Intrinsics.areEqual(this.img, commandGood.img) && this.maxPrice == commandGood.maxPrice && this.minPrice == commandGood.minPrice && this.markingPrice == commandGood.markingPrice && this.baseMinPrice == commandGood.baseMinPrice && this.discountMinPrice == commandGood.discountMinPrice && Intrinsics.areEqual(this.basePricePrefix, commandGood.basePricePrefix) && Intrinsics.areEqual(this.discountPricePrefix, commandGood.discountPricePrefix);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.sales) * 31;
        UrlModel urlModel = this.img;
        int iHashCode2 = (iHashCode + (urlModel != null ? urlModel.hashCode() : 0)) * 31;
        long j = this.maxPrice;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.minPrice;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.markingPrice;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.baseMinPrice;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.discountMinPrice;
        return ((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.basePricePrefix.hashCode()) * 31) + this.discountPricePrefix.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandGood(title=");
        sb.append(this.title);
        sb.append(", sales=");
        sb.append(this.sales);
        sb.append(", img=");
        sb.append(this.img);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", minPrice=");
        sb.append(this.minPrice);
        sb.append(", markingPrice=");
        sb.append(this.markingPrice);
        sb.append(", baseMinPrice=");
        sb.append(this.baseMinPrice);
        sb.append(", discountMinPrice=");
        sb.append(this.discountMinPrice);
        sb.append(", basePricePrefix=");
        sb.append(this.basePricePrefix);
        sb.append(", discountPricePrefix=");
        sb.append(this.discountPricePrefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getBaseMinPrice() {
        return this.baseMinPrice;
    }

    public final String getBasePricePrefix() {
        return this.basePricePrefix;
    }

    public final long getDiscountMinPrice() {
        return this.discountMinPrice;
    }

    public final String getDiscountPricePrefix() {
        return this.discountPricePrefix;
    }

    public final UrlModel getImg() {
        return this.img;
    }

    public final long getMarkingPrice() {
        return this.markingPrice;
    }

    public final long getMaxPrice() {
        return this.maxPrice;
    }

    public final long getMinPrice() {
        return this.minPrice;
    }

    public final int getSales() {
        return this.sales;
    }

    public final String getTitle() {
        return this.title;
    }

    public CommandGood() {
        this("", 0, null, 0L, 0L, 0L, 0L, 0L, "", "");
    }

    public CommandGood(String str, int i, UrlModel urlModel, long j, long j2, long j3, long j4, long j5, String basePricePrefix, String discountPricePrefix) {
        Intrinsics.checkNotNullParameter(basePricePrefix, "basePricePrefix");
        Intrinsics.checkNotNullParameter(discountPricePrefix, "discountPricePrefix");
        this.title = str;
        this.sales = i;
        this.img = urlModel;
        this.maxPrice = j;
        this.minPrice = j2;
        this.markingPrice = j3;
        this.baseMinPrice = j4;
        this.discountMinPrice = j5;
        this.basePricePrefix = basePricePrefix;
        this.discountPricePrefix = discountPricePrefix;
    }
}
