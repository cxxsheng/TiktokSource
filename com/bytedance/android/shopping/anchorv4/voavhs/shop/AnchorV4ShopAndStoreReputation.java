package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import com.bytedance.android.shopping.anchorv4.dto.components.LynxCardComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ShopAndStoreReputation implements Serializable {

    @SerializedName("divider_color")
    public final String dividerColor;

    @SerializedName("lynx_reputation")
    public final LynxCardComponent lynxReputation;

    @SerializedName("shop_follower_section")
    public final List<TextElement> shopFollowerCount;

    @SerializedName("shop_sell_section")
    public final List<TextElement> shopSellNum;

    @SerializedName("shop_score_section")
    public final List<TagsScrollBoxComponent> subScoreList;

    public final AnchorV4ShopAndStoreReputation copy(List<TextElement> list, List<TextElement> list2, List<TagsScrollBoxComponent> list3, String str, LynxCardComponent lynxCardComponent) {
        return new AnchorV4ShopAndStoreReputation(list, list2, list3, str, lynxCardComponent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ShopAndStoreReputation)) {
            return false;
        }
        AnchorV4ShopAndStoreReputation anchorV4ShopAndStoreReputation = (AnchorV4ShopAndStoreReputation) obj;
        return Intrinsics.areEqual(this.shopFollowerCount, anchorV4ShopAndStoreReputation.shopFollowerCount) && Intrinsics.areEqual(this.shopSellNum, anchorV4ShopAndStoreReputation.shopSellNum) && Intrinsics.areEqual(this.subScoreList, anchorV4ShopAndStoreReputation.subScoreList) && Intrinsics.areEqual(this.dividerColor, anchorV4ShopAndStoreReputation.dividerColor) && Intrinsics.areEqual(this.lynxReputation, anchorV4ShopAndStoreReputation.lynxReputation);
    }

    public int hashCode() {
        List<TextElement> list = this.shopFollowerCount;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<TextElement> list2 = this.shopSellNum;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<TagsScrollBoxComponent> list3 = this.subScoreList;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.dividerColor;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LynxCardComponent lynxCardComponent = this.lynxReputation;
        return iHashCode4 + (lynxCardComponent != null ? lynxCardComponent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ShopAndStoreReputation(shopFollowerCount=");
        sb.append(this.shopFollowerCount);
        sb.append(", shopSellNum=");
        sb.append(this.shopSellNum);
        sb.append(", subScoreList=");
        sb.append(this.subScoreList);
        sb.append(", dividerColor=");
        sb.append(this.dividerColor);
        sb.append(", lynxReputation=");
        sb.append(this.lynxReputation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDividerColor() {
        return this.dividerColor;
    }

    public final LynxCardComponent getLynxReputation() {
        return this.lynxReputation;
    }

    public final List<TextElement> getShopFollowerCount() {
        return this.shopFollowerCount;
    }

    public final List<TextElement> getShopSellNum() {
        return this.shopSellNum;
    }

    public final List<TagsScrollBoxComponent> getSubScoreList() {
        return this.subScoreList;
    }

    public AnchorV4ShopAndStoreReputation() {
        this(null, null, null, null, null);
    }

    public AnchorV4ShopAndStoreReputation(List<TextElement> list, List<TextElement> list2, List<TagsScrollBoxComponent> list3, String str, LynxCardComponent lynxCardComponent) {
        this.shopFollowerCount = list;
        this.shopSellNum = list2;
        this.subScoreList = list3;
        this.dividerColor = str;
        this.lynxReputation = lynxCardComponent;
    }
}
