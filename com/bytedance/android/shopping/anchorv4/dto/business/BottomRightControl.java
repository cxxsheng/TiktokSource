package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomRightControl implements Serializable {

    @SerializedName("back_to_top_btn")
    public final BottomRightWidgetParam backToTopBtn;

    @SerializedName("shop_entry")
    public final BottomRightWidgetParam shopEntry;

    @SerializedName("small_window")
    public final BottomRightWidgetParam smallWindow;

    public final BottomRightControl copy(BottomRightWidgetParam bottomRightWidgetParam, BottomRightWidgetParam bottomRightWidgetParam2, BottomRightWidgetParam bottomRightWidgetParam3) {
        return new BottomRightControl(bottomRightWidgetParam, bottomRightWidgetParam2, bottomRightWidgetParam3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomRightControl)) {
            return false;
        }
        BottomRightControl bottomRightControl = (BottomRightControl) obj;
        return Intrinsics.areEqual(this.smallWindow, bottomRightControl.smallWindow) && Intrinsics.areEqual(this.shopEntry, bottomRightControl.shopEntry) && Intrinsics.areEqual(this.backToTopBtn, bottomRightControl.backToTopBtn);
    }

    public int hashCode() {
        BottomRightWidgetParam bottomRightWidgetParam = this.smallWindow;
        int iHashCode = (bottomRightWidgetParam == null ? 0 : bottomRightWidgetParam.hashCode()) * 31;
        BottomRightWidgetParam bottomRightWidgetParam2 = this.shopEntry;
        int iHashCode2 = (iHashCode + (bottomRightWidgetParam2 == null ? 0 : bottomRightWidgetParam2.hashCode())) * 31;
        BottomRightWidgetParam bottomRightWidgetParam3 = this.backToTopBtn;
        return iHashCode2 + (bottomRightWidgetParam3 != null ? bottomRightWidgetParam3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomRightControl(smallWindow=");
        sb.append(this.smallWindow);
        sb.append(", shopEntry=");
        sb.append(this.shopEntry);
        sb.append(", backToTopBtn=");
        sb.append(this.backToTopBtn);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BottomRightWidgetParam getBackToTopBtn() {
        return this.backToTopBtn;
    }

    public final BottomRightWidgetParam getShopEntry() {
        return this.shopEntry;
    }

    public final BottomRightWidgetParam getSmallWindow() {
        return this.smallWindow;
    }

    public BottomRightControl() {
        this(null, null, null);
    }

    public BottomRightControl(BottomRightWidgetParam bottomRightWidgetParam, BottomRightWidgetParam bottomRightWidgetParam2, BottomRightWidgetParam bottomRightWidgetParam3) {
        this.smallWindow = bottomRightWidgetParam;
        this.shopEntry = bottomRightWidgetParam2;
        this.backToTopBtn = bottomRightWidgetParam3;
    }
}
