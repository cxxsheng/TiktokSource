package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.Padding;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4LogisticsAndCouponDisplay implements Serializable {

    @SerializedName("service_background")
    public final Background background;

    @SerializedName("guarantee_header")
    public final LongContentLabelComponent guaranteeHeader;

    @SerializedName("padding")
    public final Padding padding;

    @SerializedName("service_detail")
    public final List<ServiceComponent> serviceDetail;

    @SerializedName("space")
    public final int space;

    public final AnchorV4LogisticsAndCouponDisplay copy(List<ServiceComponent> list, LongContentLabelComponent longContentLabelComponent, Background background, int i, Padding padding) {
        return new AnchorV4LogisticsAndCouponDisplay(list, longContentLabelComponent, background, i, padding);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4LogisticsAndCouponDisplay)) {
            return false;
        }
        AnchorV4LogisticsAndCouponDisplay anchorV4LogisticsAndCouponDisplay = (AnchorV4LogisticsAndCouponDisplay) obj;
        return Intrinsics.areEqual(this.serviceDetail, anchorV4LogisticsAndCouponDisplay.serviceDetail) && Intrinsics.areEqual(this.guaranteeHeader, anchorV4LogisticsAndCouponDisplay.guaranteeHeader) && Intrinsics.areEqual(this.background, anchorV4LogisticsAndCouponDisplay.background) && this.space == anchorV4LogisticsAndCouponDisplay.space && Intrinsics.areEqual(this.padding, anchorV4LogisticsAndCouponDisplay.padding);
    }

    public int hashCode() {
        List<ServiceComponent> list = this.serviceDetail;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LongContentLabelComponent longContentLabelComponent = this.guaranteeHeader;
        int iHashCode2 = (iHashCode + (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode())) * 31;
        Background background = this.background;
        int iHashCode3 = (((iHashCode2 + (background == null ? 0 : background.hashCode())) * 31) + this.space) * 31;
        Padding padding = this.padding;
        return iHashCode3 + (padding != null ? padding.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4LogisticsAndCouponDisplay(serviceDetail=");
        sb.append(this.serviceDetail);
        sb.append(", guaranteeHeader=");
        sb.append(this.guaranteeHeader);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", padding=");
        sb.append(this.padding);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Background getBackground() {
        return this.background;
    }

    public final LongContentLabelComponent getGuaranteeHeader() {
        return this.guaranteeHeader;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final List<ServiceComponent> getServiceDetail() {
        return this.serviceDetail;
    }

    public final int getSpace() {
        return this.space;
    }

    public AnchorV4LogisticsAndCouponDisplay() {
        this(null, null, null, 0, null);
    }

    public AnchorV4LogisticsAndCouponDisplay(List<ServiceComponent> list, LongContentLabelComponent longContentLabelComponent, Background background, int i, Padding padding) {
        this.serviceDetail = list;
        this.guaranteeHeader = longContentLabelComponent;
        this.background = background;
        this.space = i;
        this.padding = padding;
    }
}
