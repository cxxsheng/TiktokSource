package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BrandIllustrationElement implements Serializable {

    @SerializedName("background_img")
    public final ECUrlModel backgroundImg;

    @SerializedName("brand_avatar")
    public final ECUrlModel brandAvatar;

    @SerializedName("brand_desc")
    public final TextElement brandDesc;

    @SerializedName("brand_name")
    public final LongContentLabelComponent brandName;

    @SerializedName("radius")
    public final Radius radius;

    public final BrandIllustrationElement copy(ECUrlModel eCUrlModel, Radius radius, ECUrlModel eCUrlModel2, LongContentLabelComponent longContentLabelComponent, TextElement textElement) {
        return new BrandIllustrationElement(eCUrlModel, radius, eCUrlModel2, longContentLabelComponent, textElement);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandIllustrationElement)) {
            return false;
        }
        BrandIllustrationElement brandIllustrationElement = (BrandIllustrationElement) obj;
        return Intrinsics.areEqual(this.backgroundImg, brandIllustrationElement.backgroundImg) && Intrinsics.areEqual(this.radius, brandIllustrationElement.radius) && Intrinsics.areEqual(this.brandAvatar, brandIllustrationElement.brandAvatar) && Intrinsics.areEqual(this.brandName, brandIllustrationElement.brandName) && Intrinsics.areEqual(this.brandDesc, brandIllustrationElement.brandDesc);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.backgroundImg;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        Radius radius = this.radius;
        int iHashCode2 = (iHashCode + (radius == null ? 0 : radius.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.brandAvatar;
        int iHashCode3 = (iHashCode2 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent = this.brandName;
        int iHashCode4 = (iHashCode3 + (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode())) * 31;
        TextElement textElement = this.brandDesc;
        return iHashCode4 + (textElement != null ? textElement.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrandIllustrationElement(backgroundImg=");
        sb.append(this.backgroundImg);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", brandAvatar=");
        sb.append(this.brandAvatar);
        sb.append(", brandName=");
        sb.append(this.brandName);
        sb.append(", brandDesc=");
        sb.append(this.brandDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getBackgroundImg() {
        return this.backgroundImg;
    }

    public final ECUrlModel getBrandAvatar() {
        return this.brandAvatar;
    }

    public final TextElement getBrandDesc() {
        return this.brandDesc;
    }

    public final LongContentLabelComponent getBrandName() {
        return this.brandName;
    }

    public final Radius getRadius() {
        return this.radius;
    }

    public BrandIllustrationElement() {
        this(null, null, null, null, null);
    }

    public BrandIllustrationElement(ECUrlModel eCUrlModel, Radius radius, ECUrlModel eCUrlModel2, LongContentLabelComponent longContentLabelComponent, TextElement textElement) {
        this.backgroundImg = eCUrlModel;
        this.radius = radius;
        this.brandAvatar = eCUrlModel2;
        this.brandName = longContentLabelComponent;
        this.brandDesc = textElement;
    }
}
