package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Padding;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DeliveryDetailElement implements Serializable {

    @SerializedName("connector")
    public final ECUrlModel connector;

    @SerializedName("padding")
    public final Padding padding;

    @SerializedName("stages")
    public final List<TextWithOneIconElement> stages;

    public final DeliveryDetailElement copy(List<TextWithOneIconElement> list, Padding padding, ECUrlModel eCUrlModel) {
        return new DeliveryDetailElement(list, padding, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeliveryDetailElement)) {
            return false;
        }
        DeliveryDetailElement deliveryDetailElement = (DeliveryDetailElement) obj;
        return Intrinsics.areEqual(this.stages, deliveryDetailElement.stages) && Intrinsics.areEqual(this.padding, deliveryDetailElement.padding) && Intrinsics.areEqual(this.connector, deliveryDetailElement.connector);
    }

    public int hashCode() {
        List<TextWithOneIconElement> list = this.stages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Padding padding = this.padding;
        int iHashCode2 = (iHashCode + (padding == null ? 0 : padding.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.connector;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliveryDetailElement(stages=");
        sb.append(this.stages);
        sb.append(", padding=");
        sb.append(this.padding);
        sb.append(", connector=");
        sb.append(this.connector);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getConnector() {
        return this.connector;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final List<TextWithOneIconElement> getStages() {
        return this.stages;
    }

    public DeliveryDetailElement() {
        this(null, null, null);
    }

    public DeliveryDetailElement(List<TextWithOneIconElement> list, Padding padding, ECUrlModel eCUrlModel) {
        this.stages = list;
        this.padding = padding;
        this.connector = eCUrlModel;
    }
}
