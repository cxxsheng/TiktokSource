package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ShopDetailMainInfo implements Serializable {

    @SerializedName("shop_rating")
    public final TextWithOneIconElement shopRating;

    @SerializedName("text_array")
    public final List<TextElement> textArray;

    public final AnchorV4ShopDetailMainInfo copy(TextWithOneIconElement textWithOneIconElement, List<TextElement> list) {
        return new AnchorV4ShopDetailMainInfo(textWithOneIconElement, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ShopDetailMainInfo)) {
            return false;
        }
        AnchorV4ShopDetailMainInfo anchorV4ShopDetailMainInfo = (AnchorV4ShopDetailMainInfo) obj;
        return Intrinsics.areEqual(this.shopRating, anchorV4ShopDetailMainInfo.shopRating) && Intrinsics.areEqual(this.textArray, anchorV4ShopDetailMainInfo.textArray);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.shopRating;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        List<TextElement> list = this.textArray;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ShopDetailMainInfo(shopRating=");
        sb.append(this.shopRating);
        sb.append(", textArray=");
        sb.append(this.textArray);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextWithOneIconElement getShopRating() {
        return this.shopRating;
    }

    public final List<TextElement> getTextArray() {
        return this.textArray;
    }

    public AnchorV4ShopDetailMainInfo() {
        this(null, null);
    }

    public AnchorV4ShopDetailMainInfo(TextWithOneIconElement textWithOneIconElement, List<TextElement> list) {
        this.shopRating = textWithOneIconElement;
        this.textArray = list;
    }
}
