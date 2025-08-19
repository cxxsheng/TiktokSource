package com.ss.android.ugc.aweme.base.widget.bottomsheet.core;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class BottomSheetConfigure implements Serializable {
    public final boolean cancelable;
    public final boolean dismissWithAction;
    public final boolean headerViewEnable;
    public final boolean isBackgroundDimEnable;
    public final int mode;
    public final float peekHeightRatio;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.mode), Float.valueOf(this.peekHeightRatio), Boolean.valueOf(this.dismissWithAction), Boolean.valueOf(this.cancelable), Boolean.valueOf(this.headerViewEnable), Boolean.valueOf(this.isBackgroundDimEnable)};
    }

    public final BottomSheetConfigure copy(int i, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        return new BottomSheetConfigure(i, f, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BottomSheetConfigure) {
            return CheckNpe.checkEqual(((BottomSheetConfigure) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BottomSheetConfigure:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    public final boolean getDismissWithAction() {
        return this.dismissWithAction;
    }

    public final boolean getHeaderViewEnable() {
        return this.headerViewEnable;
    }

    public final int getMode() {
        return this.mode;
    }

    public final float getPeekHeightRatio() {
        return this.peekHeightRatio;
    }

    public final boolean isBackgroundDimEnable() {
        return this.isBackgroundDimEnable;
    }

    public BottomSheetConfigure() {
        this(1, 0.75f, true, true, true, false);
    }

    public BottomSheetConfigure(int i, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        this.mode = i;
        this.peekHeightRatio = f;
        this.dismissWithAction = z;
        this.cancelable = z2;
        this.headerViewEnable = z3;
        this.isBackgroundDimEnable = z4;
    }
}
