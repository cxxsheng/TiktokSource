package com.bytedance.dux.popover;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PopoverHelperKt {
    public static final void showPopoverSmartly(DuxPopover duxPopover, View anchor, int i, boolean z, float f, int i2, int i3, boolean z2) {
        Intrinsics.checkNotNullParameter(duxPopover, "<this>");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        PopoverHelper.LIZ.showPopoverSmartly(duxPopover, anchor, i, z, f, i2, i3, z2);
    }
}
