package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Padding;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class QualityEmphasizeElement implements Serializable {

    @SerializedName("background_img")
    public final ECUrlModel backgroundImg;

    @SerializedName("desc")
    public final TextElement desc;

    @SerializedName("padding")
    public final Padding padding;

    @SerializedName("radius")
    public final Radius radius;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final TextElement title;

    public final QualityEmphasizeElement copy(ECUrlModel eCUrlModel, TextElement textElement, TextElement textElement2, Radius radius, Padding padding) {
        return new QualityEmphasizeElement(eCUrlModel, textElement, textElement2, radius, padding);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QualityEmphasizeElement)) {
            return false;
        }
        QualityEmphasizeElement qualityEmphasizeElement = (QualityEmphasizeElement) obj;
        return Intrinsics.areEqual(this.backgroundImg, qualityEmphasizeElement.backgroundImg) && Intrinsics.areEqual(this.title, qualityEmphasizeElement.title) && Intrinsics.areEqual(this.desc, qualityEmphasizeElement.desc) && Intrinsics.areEqual(this.radius, qualityEmphasizeElement.radius) && Intrinsics.areEqual(this.padding, qualityEmphasizeElement.padding);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.backgroundImg;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        TextElement textElement = this.title;
        int iHashCode2 = (iHashCode + (textElement == null ? 0 : textElement.hashCode())) * 31;
        TextElement textElement2 = this.desc;
        int iHashCode3 = (iHashCode2 + (textElement2 == null ? 0 : textElement2.hashCode())) * 31;
        Radius radius = this.radius;
        int iHashCode4 = (iHashCode3 + (radius == null ? 0 : radius.hashCode())) * 31;
        Padding padding = this.padding;
        return iHashCode4 + (padding != null ? padding.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QualityEmphasizeElement(backgroundImg=");
        sb.append(this.backgroundImg);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", padding=");
        sb.append(this.padding);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getBackgroundImg() {
        return this.backgroundImg;
    }

    public final TextElement getDesc() {
        return this.desc;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final Radius getRadius() {
        return this.radius;
    }

    public final TextElement getTitle() {
        return this.title;
    }

    public QualityEmphasizeElement() {
        this(null, null, null, null, null);
    }

    public QualityEmphasizeElement(ECUrlModel eCUrlModel, TextElement textElement, TextElement textElement2, Radius radius, Padding padding) {
        this.backgroundImg = eCUrlModel;
        this.title = textElement;
        this.desc = textElement2;
        this.radius = radius;
        this.padding = padding;
    }
}
