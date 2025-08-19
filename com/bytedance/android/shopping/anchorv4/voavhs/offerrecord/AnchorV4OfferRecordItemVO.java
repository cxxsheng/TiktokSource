package com.bytedance.android.shopping.anchorv4.voavhs.offerrecord;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4OfferRecordItemVO implements Serializable {

    @SerializedName("author")
    public final LongContentLabelComponent author;

    @SerializedName("date_time")
    public final TextElement dateTime;

    @SerializedName("price")
    public final PriceElement price;

    public final AnchorV4OfferRecordItemVO copy(PriceElement priceElement, LongContentLabelComponent longContentLabelComponent, TextElement textElement) {
        return new AnchorV4OfferRecordItemVO(priceElement, longContentLabelComponent, textElement);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4OfferRecordItemVO)) {
            return false;
        }
        AnchorV4OfferRecordItemVO anchorV4OfferRecordItemVO = (AnchorV4OfferRecordItemVO) obj;
        return Intrinsics.areEqual(this.price, anchorV4OfferRecordItemVO.price) && Intrinsics.areEqual(this.author, anchorV4OfferRecordItemVO.author) && Intrinsics.areEqual(this.dateTime, anchorV4OfferRecordItemVO.dateTime);
    }

    public int hashCode() {
        PriceElement priceElement = this.price;
        int iHashCode = (priceElement == null ? 0 : priceElement.hashCode()) * 31;
        LongContentLabelComponent longContentLabelComponent = this.author;
        int iHashCode2 = (iHashCode + (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode())) * 31;
        TextElement textElement = this.dateTime;
        return iHashCode2 + (textElement != null ? textElement.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4OfferRecordItemVO(price=");
        sb.append(this.price);
        sb.append(", author=");
        sb.append(this.author);
        sb.append(", dateTime=");
        sb.append(this.dateTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LongContentLabelComponent getAuthor() {
        return this.author;
    }

    public final TextElement getDateTime() {
        return this.dateTime;
    }

    public final PriceElement getPrice() {
        return this.price;
    }

    public AnchorV4OfferRecordItemVO() {
        this(null, null, null);
    }

    public AnchorV4OfferRecordItemVO(PriceElement priceElement, LongContentLabelComponent longContentLabelComponent, TextElement textElement) {
        this.price = priceElement;
        this.author = longContentLabelComponent;
        this.dateTime = textElement;
    }
}
