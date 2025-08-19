package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.business.SkuBaseInfoDataModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuBaseInfoComponent implements Serializable {

    @SerializedName("main_sku_image")
    public final MediaBoxElement mainSkuImage;

    @SerializedName("more_sku_info_content")
    public final TextWithOneIconElement moreSkuInfoContent;

    @SerializedName("selected_index")
    public final int selectedIndex;

    @SerializedName("sku_num_content")
    public final TextElement skuNumContent;

    @SerializedName("sku_price_list")
    public final List<SkuBaseInfoDataModel> skuPriceList;

    @SerializedName("text_space")
    public final int textSpace;

    @SerializedName("thumbnail")
    public final MediaScrollBoxComponent thumbnail;

    public final SkuBaseInfoComponent copy(MediaBoxElement mediaBoxElement, TextElement textElement, int i, MediaScrollBoxComponent mediaScrollBoxComponent, TextWithOneIconElement textWithOneIconElement, int i2, List<SkuBaseInfoDataModel> list) {
        return new SkuBaseInfoComponent(mediaBoxElement, textElement, i, mediaScrollBoxComponent, textWithOneIconElement, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuBaseInfoComponent)) {
            return false;
        }
        SkuBaseInfoComponent skuBaseInfoComponent = (SkuBaseInfoComponent) obj;
        return Intrinsics.areEqual(this.mainSkuImage, skuBaseInfoComponent.mainSkuImage) && Intrinsics.areEqual(this.skuNumContent, skuBaseInfoComponent.skuNumContent) && this.textSpace == skuBaseInfoComponent.textSpace && Intrinsics.areEqual(this.thumbnail, skuBaseInfoComponent.thumbnail) && Intrinsics.areEqual(this.moreSkuInfoContent, skuBaseInfoComponent.moreSkuInfoContent) && this.selectedIndex == skuBaseInfoComponent.selectedIndex && Intrinsics.areEqual(this.skuPriceList, skuBaseInfoComponent.skuPriceList);
    }

    public int hashCode() {
        MediaBoxElement mediaBoxElement = this.mainSkuImage;
        int iHashCode = (mediaBoxElement == null ? 0 : mediaBoxElement.hashCode()) * 31;
        TextElement textElement = this.skuNumContent;
        int iHashCode2 = (((iHashCode + (textElement == null ? 0 : textElement.hashCode())) * 31) + this.textSpace) * 31;
        MediaScrollBoxComponent mediaScrollBoxComponent = this.thumbnail;
        int iHashCode3 = (iHashCode2 + (mediaScrollBoxComponent == null ? 0 : mediaScrollBoxComponent.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement = this.moreSkuInfoContent;
        int iHashCode4 = (((iHashCode3 + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31) + this.selectedIndex) * 31;
        List<SkuBaseInfoDataModel> list = this.skuPriceList;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuBaseInfoComponent(mainSkuImage=");
        sb.append(this.mainSkuImage);
        sb.append(", skuNumContent=");
        sb.append(this.skuNumContent);
        sb.append(", textSpace=");
        sb.append(this.textSpace);
        sb.append(", thumbnail=");
        sb.append(this.thumbnail);
        sb.append(", moreSkuInfoContent=");
        sb.append(this.moreSkuInfoContent);
        sb.append(", selectedIndex=");
        sb.append(this.selectedIndex);
        sb.append(", skuPriceList=");
        sb.append(this.skuPriceList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MediaBoxElement getMainSkuImage() {
        return this.mainSkuImage;
    }

    public final TextWithOneIconElement getMoreSkuInfoContent() {
        return this.moreSkuInfoContent;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final TextElement getSkuNumContent() {
        return this.skuNumContent;
    }

    public final List<SkuBaseInfoDataModel> getSkuPriceList() {
        return this.skuPriceList;
    }

    public final int getTextSpace() {
        return this.textSpace;
    }

    public final MediaScrollBoxComponent getThumbnail() {
        return this.thumbnail;
    }

    public SkuBaseInfoComponent() {
        this(null, null, 10, null, null, -1, null);
    }

    public SkuBaseInfoComponent(MediaBoxElement mediaBoxElement, TextElement textElement, int i, MediaScrollBoxComponent mediaScrollBoxComponent, TextWithOneIconElement textWithOneIconElement, int i2, List<SkuBaseInfoDataModel> list) {
        this.mainSkuImage = mediaBoxElement;
        this.skuNumContent = textElement;
        this.textSpace = i;
        this.thumbnail = mediaScrollBoxComponent;
        this.moreSkuInfoContent = textWithOneIconElement;
        this.selectedIndex = i2;
        this.skuPriceList = list;
    }
}
