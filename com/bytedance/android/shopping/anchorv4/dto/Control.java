package com.bytedance.android.shopping.anchorv4.dto;

import X.C328260Cn7;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Control implements Serializable {

    @SerializedName("detail_control")
    public final boolean detailControl;

    @SerializedName("gul_control")
    public final boolean gulControl;

    @SerializedName("long_connection_enabled")
    public final boolean longConnectionEnabled;

    @SerializedName("page_slide_actions_offset")
    public final int pageSlideActionsOffset;

    @SerializedName("popup_when_close")
    public final C328260Cn7 popupWithClose;

    @SerializedName("search_words_control")
    public final boolean searchWordsControl;

    @SerializedName("shop_recommends_control")
    public final boolean shopRecommendsControl;

    @SerializedName("should_optimize_half_container_close_interaction")
    public final boolean shouldOptimizeHalfContainerCloseInteraction;

    public final Control copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, C328260Cn7 c328260Cn7, int i, boolean z6) {
        return new Control(z, z2, z3, z4, z5, c328260Cn7, i, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Control)) {
            return false;
        }
        Control control = (Control) obj;
        return this.gulControl == control.gulControl && this.shopRecommendsControl == control.shopRecommendsControl && this.detailControl == control.detailControl && this.searchWordsControl == control.searchWordsControl && this.longConnectionEnabled == control.longConnectionEnabled && Intrinsics.areEqual(this.popupWithClose, control.popupWithClose) && this.pageSlideActionsOffset == control.pageSlideActionsOffset && this.shouldOptimizeHalfContainerCloseInteraction == control.shouldOptimizeHalfContainerCloseInteraction;
    }

    public int hashCode() {
        int i = (((((((((this.gulControl ? 1231 : 1237) * 31) + (this.shopRecommendsControl ? 1231 : 1237)) * 31) + (this.detailControl ? 1231 : 1237)) * 31) + (this.searchWordsControl ? 1231 : 1237)) * 31) + (this.longConnectionEnabled ? 1231 : 1237)) * 31;
        C328260Cn7 c328260Cn7 = this.popupWithClose;
        return ((((i + (c328260Cn7 == null ? 0 : c328260Cn7.hashCode())) * 31) + this.pageSlideActionsOffset) * 31) + (this.shouldOptimizeHalfContainerCloseInteraction ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Control(gulControl=");
        sb.append(this.gulControl);
        sb.append(", shopRecommendsControl=");
        sb.append(this.shopRecommendsControl);
        sb.append(", detailControl=");
        sb.append(this.detailControl);
        sb.append(", searchWordsControl=");
        sb.append(this.searchWordsControl);
        sb.append(", longConnectionEnabled=");
        sb.append(this.longConnectionEnabled);
        sb.append(", popupWithClose=");
        sb.append(this.popupWithClose);
        sb.append(", pageSlideActionsOffset=");
        sb.append(this.pageSlideActionsOffset);
        sb.append(", shouldOptimizeHalfContainerCloseInteraction=");
        sb.append(this.shouldOptimizeHalfContainerCloseInteraction);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDetailControl() {
        return this.detailControl;
    }

    public final boolean getGulControl() {
        return this.gulControl;
    }

    public final boolean getLongConnectionEnabled() {
        return this.longConnectionEnabled;
    }

    public final int getPageSlideActionsOffset() {
        return this.pageSlideActionsOffset;
    }

    public final C328260Cn7 getPopupWithClose() {
        return this.popupWithClose;
    }

    public final boolean getSearchWordsControl() {
        return this.searchWordsControl;
    }

    public final boolean getShopRecommendsControl() {
        return this.shopRecommendsControl;
    }

    public final boolean getShouldOptimizeHalfContainerCloseInteraction() {
        return this.shouldOptimizeHalfContainerCloseInteraction;
    }

    public Control() {
        this(false, true, true, true, false, null, 0, false);
    }

    public Control(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, C328260Cn7 c328260Cn7, int i, boolean z6) {
        this.gulControl = z;
        this.shopRecommendsControl = z2;
        this.detailControl = z3;
        this.searchWordsControl = z4;
        this.longConnectionEnabled = z5;
        this.popupWithClose = c328260Cn7;
        this.pageSlideActionsOffset = i;
        this.shouldOptimizeHalfContainerCloseInteraction = z6;
    }
}
