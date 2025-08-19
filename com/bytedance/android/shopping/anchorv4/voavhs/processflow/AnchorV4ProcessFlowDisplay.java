package com.bytedance.android.shopping.anchorv4.voavhs.processflow;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ProcessFlowDisplay implements Serializable {

    @SerializedName("process_items")
    public final List<TextWithOneIconElement> processItems;

    @SerializedName("process_title")
    public final LongContentLabelComponent processTitle;

    public final AnchorV4ProcessFlowDisplay copy(LongContentLabelComponent longContentLabelComponent, List<TextWithOneIconElement> list) {
        return new AnchorV4ProcessFlowDisplay(longContentLabelComponent, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ProcessFlowDisplay)) {
            return false;
        }
        AnchorV4ProcessFlowDisplay anchorV4ProcessFlowDisplay = (AnchorV4ProcessFlowDisplay) obj;
        return Intrinsics.areEqual(this.processTitle, anchorV4ProcessFlowDisplay.processTitle) && Intrinsics.areEqual(this.processItems, anchorV4ProcessFlowDisplay.processItems);
    }

    public int hashCode() {
        LongContentLabelComponent longContentLabelComponent = this.processTitle;
        int iHashCode = (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode()) * 31;
        List<TextWithOneIconElement> list = this.processItems;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ProcessFlowDisplay(processTitle=");
        sb.append(this.processTitle);
        sb.append(", processItems=");
        sb.append(this.processItems);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TextWithOneIconElement> getProcessItems() {
        return this.processItems;
    }

    public final LongContentLabelComponent getProcessTitle() {
        return this.processTitle;
    }

    public AnchorV4ProcessFlowDisplay() {
        this(null, null);
    }

    public AnchorV4ProcessFlowDisplay(LongContentLabelComponent longContentLabelComponent, List<TextWithOneIconElement> list) {
        this.processTitle = longContentLabelComponent;
        this.processItems = list;
    }
}
