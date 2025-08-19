package com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog;

import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PadBubbleDialogAnchorConfig implements Serializable {
    public final Pair<Integer, Integer> anchorPosition;
    public final Pair<Integer, Integer> anchorSize;
    public final PadBubbleDialogArrowDirection arrowDirection;
    public final float arrowOffset;
    public final PadBubbleDialogArrowPosition arrowPosition;
    public final int customArrowDrawableResId;
    public final PadBubbleDialogType dialogType;
    public final boolean isOpenInSplitScreen;
    public final boolean needConfigWindowChange;
    public final boolean needConstrainedHeight;
    public final int portraitOffset;
    public final boolean useStartTopPosMargin;
    public final Pair<Integer, Integer> verticalBiasDp;

    public final Pair<Integer, Integer> getAnchorPosition() {
        return this.anchorPosition;
    }

    public final Pair<Integer, Integer> getAnchorSize() {
        return this.anchorSize;
    }

    public final PadBubbleDialogArrowDirection getArrowDirection() {
        return this.arrowDirection;
    }

    public final float getArrowOffset() {
        return this.arrowOffset;
    }

    public final PadBubbleDialogArrowPosition getArrowPosition() {
        return this.arrowPosition;
    }

    public final int getCustomArrowDrawableResId() {
        return this.customArrowDrawableResId;
    }

    public final PadBubbleDialogType getDialogType() {
        return this.dialogType;
    }

    public final boolean getNeedConfigWindowChange() {
        return this.needConfigWindowChange;
    }

    public final boolean getNeedConstrainedHeight() {
        return this.needConstrainedHeight;
    }

    public final int getPortraitOffset() {
        return this.portraitOffset;
    }

    public final boolean getUseStartTopPosMargin() {
        return this.useStartTopPosMargin;
    }

    public final Pair<Integer, Integer> getVerticalBiasDp() {
        return this.verticalBiasDp;
    }

    public final boolean isOpenInSplitScreen() {
        return this.isOpenInSplitScreen;
    }

    public PadBubbleDialogAnchorConfig(Pair<Integer, Integer> anchorPosition, Pair<Integer, Integer> anchorSize, PadBubbleDialogArrowDirection arrowDirection, PadBubbleDialogArrowPosition arrowPosition, float f, int i, boolean z, PadBubbleDialogType dialogType, boolean z2, Pair<Integer, Integer> verticalBiasDp, boolean z3, boolean z4, int i2) {
        Intrinsics.checkNotNullParameter(anchorPosition, "anchorPosition");
        Intrinsics.checkNotNullParameter(anchorSize, "anchorSize");
        Intrinsics.checkNotNullParameter(arrowDirection, "arrowDirection");
        Intrinsics.checkNotNullParameter(arrowPosition, "arrowPosition");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        Intrinsics.checkNotNullParameter(verticalBiasDp, "verticalBiasDp");
        this.anchorPosition = anchorPosition;
        this.anchorSize = anchorSize;
        this.arrowDirection = arrowDirection;
        this.arrowPosition = arrowPosition;
        this.arrowOffset = f;
        this.portraitOffset = i;
        this.useStartTopPosMargin = z;
        this.dialogType = dialogType;
        this.needConfigWindowChange = z2;
        this.verticalBiasDp = verticalBiasDp;
        this.isOpenInSplitScreen = z3;
        this.needConstrainedHeight = z4;
        this.customArrowDrawableResId = i2;
    }
}
