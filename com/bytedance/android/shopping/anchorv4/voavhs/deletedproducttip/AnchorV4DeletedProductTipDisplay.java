package com.bytedance.android.shopping.anchorv4.voavhs.deletedproducttip;

import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4DeletedProductTipDisplay implements Serializable {

    @SerializedName("deleted_tip")
    public final TextWithOneIconElement deletedTip;

    public final AnchorV4DeletedProductTipDisplay copy(TextWithOneIconElement textWithOneIconElement) {
        return new AnchorV4DeletedProductTipDisplay(textWithOneIconElement);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnchorV4DeletedProductTipDisplay) && Intrinsics.areEqual(this.deletedTip, ((AnchorV4DeletedProductTipDisplay) obj).deletedTip);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.deletedTip;
        if (textWithOneIconElement == null) {
            return 0;
        }
        return textWithOneIconElement.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4DeletedProductTipDisplay(deletedTip=");
        sb.append(this.deletedTip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextWithOneIconElement getDeletedTip() {
        return this.deletedTip;
    }

    public AnchorV4DeletedProductTipDisplay() {
        this(null);
    }

    public AnchorV4DeletedProductTipDisplay(TextWithOneIconElement textWithOneIconElement) {
        this.deletedTip = textWithOneIconElement;
    }
}
