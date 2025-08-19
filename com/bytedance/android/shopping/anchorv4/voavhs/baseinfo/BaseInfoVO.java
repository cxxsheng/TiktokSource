package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.LongTitleComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.SkuBaseInfoComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BaseInfoVO implements Serializable {

    @SerializedName("bottom_tag_list")
    public final List<LongContentLabelComponent> bottomTagsList;

    @SerializedName("discount_price")
    public final PriceElement discountPrice;

    @SerializedName("goods_title")
    public final LongTitleComponent goodsTitle;

    @SerializedName("market_price")
    public final PriceElement marketPrice;

    @SerializedName("price")
    public final PriceElement price;

    @SerializedName("sales")
    public final TextElement sales;

    @SerializedName("sku_info")
    public final SkuBaseInfoComponent skuInfo;

    @SerializedName("tags_list")
    public final List<LongContentLabelComponent> tagsList;

    @SerializedName("user_like")
    public final TagsScrollBoxComponent userLike;

    public final BaseInfoVO copy(SkuBaseInfoComponent skuBaseInfoComponent, List<? extends LongContentLabelComponent> list, LongTitleComponent longTitleComponent, List<? extends LongContentLabelComponent> list2, PriceElement priceElement, PriceElement priceElement2, PriceElement priceElement3, TextElement textElement, TagsScrollBoxComponent tagsScrollBoxComponent) {
        return new BaseInfoVO(skuBaseInfoComponent, list, longTitleComponent, list2, priceElement, priceElement2, priceElement3, textElement, tagsScrollBoxComponent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseInfoVO)) {
            return false;
        }
        BaseInfoVO baseInfoVO = (BaseInfoVO) obj;
        return Intrinsics.areEqual(this.skuInfo, baseInfoVO.skuInfo) && Intrinsics.areEqual(this.tagsList, baseInfoVO.tagsList) && Intrinsics.areEqual(this.goodsTitle, baseInfoVO.goodsTitle) && Intrinsics.areEqual(this.bottomTagsList, baseInfoVO.bottomTagsList) && Intrinsics.areEqual(this.marketPrice, baseInfoVO.marketPrice) && Intrinsics.areEqual(this.discountPrice, baseInfoVO.discountPrice) && Intrinsics.areEqual(this.price, baseInfoVO.price) && Intrinsics.areEqual(this.sales, baseInfoVO.sales) && Intrinsics.areEqual(this.userLike, baseInfoVO.userLike);
    }

    public int hashCode() {
        SkuBaseInfoComponent skuBaseInfoComponent = this.skuInfo;
        int iHashCode = (skuBaseInfoComponent == null ? 0 : skuBaseInfoComponent.hashCode()) * 31;
        List<LongContentLabelComponent> list = this.tagsList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LongTitleComponent longTitleComponent = this.goodsTitle;
        int iHashCode3 = (iHashCode2 + (longTitleComponent == null ? 0 : longTitleComponent.hashCode())) * 31;
        List<LongContentLabelComponent> list2 = this.bottomTagsList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PriceElement priceElement = this.marketPrice;
        int iHashCode5 = (iHashCode4 + (priceElement == null ? 0 : priceElement.hashCode())) * 31;
        PriceElement priceElement2 = this.discountPrice;
        int iHashCode6 = (iHashCode5 + (priceElement2 == null ? 0 : priceElement2.hashCode())) * 31;
        PriceElement priceElement3 = this.price;
        int iHashCode7 = (iHashCode6 + (priceElement3 == null ? 0 : priceElement3.hashCode())) * 31;
        TextElement textElement = this.sales;
        int iHashCode8 = (iHashCode7 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent = this.userLike;
        return iHashCode8 + (tagsScrollBoxComponent != null ? tagsScrollBoxComponent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseInfoVO(skuInfo=");
        sb.append(this.skuInfo);
        sb.append(", tagsList=");
        sb.append(this.tagsList);
        sb.append(", goodsTitle=");
        sb.append(this.goodsTitle);
        sb.append(", bottomTagsList=");
        sb.append(this.bottomTagsList);
        sb.append(", marketPrice=");
        sb.append(this.marketPrice);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", sales=");
        sb.append(this.sales);
        sb.append(", userLike=");
        sb.append(this.userLike);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LongContentLabelComponent> getBottomTagsList() {
        return this.bottomTagsList;
    }

    public final PriceElement getDiscountPrice() {
        return this.discountPrice;
    }

    public final LongTitleComponent getGoodsTitle() {
        return this.goodsTitle;
    }

    public final PriceElement getMarketPrice() {
        return this.marketPrice;
    }

    public final PriceElement getPrice() {
        return this.price;
    }

    public final TextElement getSales() {
        return this.sales;
    }

    public final SkuBaseInfoComponent getSkuInfo() {
        return this.skuInfo;
    }

    public final List<LongContentLabelComponent> getTagsList() {
        return this.tagsList;
    }

    public final TagsScrollBoxComponent getUserLike() {
        return this.userLike;
    }

    public BaseInfoVO() {
        this(null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseInfoVO(SkuBaseInfoComponent skuBaseInfoComponent, List<? extends LongContentLabelComponent> list, LongTitleComponent longTitleComponent, List<? extends LongContentLabelComponent> list2, PriceElement priceElement, PriceElement priceElement2, PriceElement priceElement3, TextElement textElement, TagsScrollBoxComponent tagsScrollBoxComponent) {
        this.skuInfo = skuBaseInfoComponent;
        this.tagsList = list;
        this.goodsTitle = longTitleComponent;
        this.bottomTagsList = list2;
        this.marketPrice = priceElement;
        this.discountPrice = priceElement2;
        this.price = priceElement3;
        this.sales = textElement;
        this.userLike = tagsScrollBoxComponent;
    }
}
