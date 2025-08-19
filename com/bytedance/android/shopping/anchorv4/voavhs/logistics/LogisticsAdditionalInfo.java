package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.android.shopping.anchorv4.dto.base.Padding;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LogisticsAdditionalInfo implements Serializable {

    @SerializedName(Constants.PHONE_BRAND)
    public final BrandIllustrationElement brand;

    @SerializedName("delivery")
    public final DeliveryDetailElement delivery;

    @SerializedName("padding")
    public final Padding padding;

    @SerializedName("quality_emphasize")
    public final List<QualityEmphasizeElement> qualityEmphasize;

    @SerializedName("space")
    public final int space;

    public final LogisticsAdditionalInfo copy(List<QualityEmphasizeElement> list, BrandIllustrationElement brandIllustrationElement, DeliveryDetailElement deliveryDetailElement, Padding padding, int i) {
        return new LogisticsAdditionalInfo(list, brandIllustrationElement, deliveryDetailElement, padding, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogisticsAdditionalInfo)) {
            return false;
        }
        LogisticsAdditionalInfo logisticsAdditionalInfo = (LogisticsAdditionalInfo) obj;
        return Intrinsics.areEqual(this.qualityEmphasize, logisticsAdditionalInfo.qualityEmphasize) && Intrinsics.areEqual(this.brand, logisticsAdditionalInfo.brand) && Intrinsics.areEqual(this.delivery, logisticsAdditionalInfo.delivery) && Intrinsics.areEqual(this.padding, logisticsAdditionalInfo.padding) && this.space == logisticsAdditionalInfo.space;
    }

    public int hashCode() {
        List<QualityEmphasizeElement> list = this.qualityEmphasize;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        BrandIllustrationElement brandIllustrationElement = this.brand;
        int iHashCode2 = (iHashCode + (brandIllustrationElement == null ? 0 : brandIllustrationElement.hashCode())) * 31;
        DeliveryDetailElement deliveryDetailElement = this.delivery;
        int iHashCode3 = (iHashCode2 + (deliveryDetailElement == null ? 0 : deliveryDetailElement.hashCode())) * 31;
        Padding padding = this.padding;
        return ((iHashCode3 + (padding != null ? padding.hashCode() : 0)) * 31) + this.space;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogisticsAdditionalInfo(qualityEmphasize=");
        sb.append(this.qualityEmphasize);
        sb.append(", brand=");
        sb.append(this.brand);
        sb.append(", delivery=");
        sb.append(this.delivery);
        sb.append(", padding=");
        sb.append(this.padding);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BrandIllustrationElement getBrand() {
        return this.brand;
    }

    public final DeliveryDetailElement getDelivery() {
        return this.delivery;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final List<QualityEmphasizeElement> getQualityEmphasize() {
        return this.qualityEmphasize;
    }

    public final int getSpace() {
        return this.space;
    }

    public LogisticsAdditionalInfo() {
        this(null, null, null, null, 0);
    }

    public LogisticsAdditionalInfo(List<QualityEmphasizeElement> list, BrandIllustrationElement brandIllustrationElement, DeliveryDetailElement deliveryDetailElement, Padding padding, int i) {
        this.qualityEmphasize = list;
        this.brand = brandIllustrationElement;
        this.delivery = deliveryDetailElement;
        this.padding = padding;
        this.space = i;
    }
}
