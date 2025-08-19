package com.bytedance.android.shopping.anchorv4.components;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShopFloatEntryDisplay implements Serializable {

    @SerializedName("entry_content")
    public final LongContentLabelComponent entryContent;

    public final ShopFloatEntryDisplay copy(LongContentLabelComponent longContentLabelComponent) {
        return new ShopFloatEntryDisplay(longContentLabelComponent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShopFloatEntryDisplay) && Intrinsics.areEqual(this.entryContent, ((ShopFloatEntryDisplay) obj).entryContent);
    }

    public int hashCode() {
        LongContentLabelComponent longContentLabelComponent = this.entryContent;
        if (longContentLabelComponent == null) {
            return 0;
        }
        return longContentLabelComponent.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopFloatEntryDisplay(entryContent=");
        sb.append(this.entryContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LongContentLabelComponent getEntryContent() {
        return this.entryContent;
    }

    public ShopFloatEntryDisplay() {
        this(null);
    }

    public ShopFloatEntryDisplay(LongContentLabelComponent longContentLabelComponent) {
        this.entryContent = longContentLabelComponent;
    }
}
