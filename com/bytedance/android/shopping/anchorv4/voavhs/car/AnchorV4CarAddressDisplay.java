package com.bytedance.android.shopping.anchorv4.voavhs.car;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CarAddressDisplay implements Serializable {

    @SerializedName("car_address")
    public final TextElement carAddress;

    @SerializedName("car_address_detail")
    public final TextElement carAddressDetail;

    @SerializedName("car_distance")
    public final TextElement carDistance;

    @SerializedName("car_title")
    public final LongContentLabelComponent carTitle;

    public final AnchorV4CarAddressDisplay copy(LongContentLabelComponent longContentLabelComponent, TextElement textElement, TextElement textElement2, TextElement textElement3) {
        return new AnchorV4CarAddressDisplay(longContentLabelComponent, textElement, textElement2, textElement3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CarAddressDisplay)) {
            return false;
        }
        AnchorV4CarAddressDisplay anchorV4CarAddressDisplay = (AnchorV4CarAddressDisplay) obj;
        return Intrinsics.areEqual(this.carTitle, anchorV4CarAddressDisplay.carTitle) && Intrinsics.areEqual(this.carAddress, anchorV4CarAddressDisplay.carAddress) && Intrinsics.areEqual(this.carDistance, anchorV4CarAddressDisplay.carDistance) && Intrinsics.areEqual(this.carAddressDetail, anchorV4CarAddressDisplay.carAddressDetail);
    }

    public int hashCode() {
        LongContentLabelComponent longContentLabelComponent = this.carTitle;
        int iHashCode = (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode()) * 31;
        TextElement textElement = this.carAddress;
        int iHashCode2 = (iHashCode + (textElement == null ? 0 : textElement.hashCode())) * 31;
        TextElement textElement2 = this.carDistance;
        int iHashCode3 = (iHashCode2 + (textElement2 == null ? 0 : textElement2.hashCode())) * 31;
        TextElement textElement3 = this.carAddressDetail;
        return iHashCode3 + (textElement3 != null ? textElement3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CarAddressDisplay(carTitle=");
        sb.append(this.carTitle);
        sb.append(", carAddress=");
        sb.append(this.carAddress);
        sb.append(", carDistance=");
        sb.append(this.carDistance);
        sb.append(", carAddressDetail=");
        sb.append(this.carAddressDetail);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextElement getCarAddress() {
        return this.carAddress;
    }

    public final TextElement getCarAddressDetail() {
        return this.carAddressDetail;
    }

    public final TextElement getCarDistance() {
        return this.carDistance;
    }

    public final LongContentLabelComponent getCarTitle() {
        return this.carTitle;
    }

    public AnchorV4CarAddressDisplay() {
        this(null, null, null, null);
    }

    public AnchorV4CarAddressDisplay(LongContentLabelComponent longContentLabelComponent, TextElement textElement, TextElement textElement2, TextElement textElement3) {
        this.carTitle = longContentLabelComponent;
        this.carAddress = textElement;
        this.carDistance = textElement2;
        this.carAddressDetail = textElement3;
    }
}
