package com.ss.ugc.android.editor.preview.editor.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CanvasAdsorptionState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CanvasAdsorptionState[] $VALUES;
    public static final CanvasAdsorptionState TO_BOTTOM;
    public static final CanvasAdsorptionState TO_LEFT;
    public static final CanvasAdsorptionState TO_RIGHT;
    public static final CanvasAdsorptionState TO_TOP;
    public final int value;

    public static EnumEntries<CanvasAdsorptionState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CanvasAdsorptionState[] values() {
        return (CanvasAdsorptionState[]) $VALUES.clone();
    }

    static {
        CanvasAdsorptionState canvasAdsorptionState = new CanvasAdsorptionState("TO_LEFT", 0, 1);
        TO_LEFT = canvasAdsorptionState;
        CanvasAdsorptionState canvasAdsorptionState2 = new CanvasAdsorptionState("TO_RIGHT", 1, 16);
        TO_RIGHT = canvasAdsorptionState2;
        CanvasAdsorptionState canvasAdsorptionState3 = new CanvasAdsorptionState("TO_TOP", 2, 256);
        TO_TOP = canvasAdsorptionState3;
        CanvasAdsorptionState canvasAdsorptionState4 = new CanvasAdsorptionState("TO_BOTTOM", 3, 4096);
        TO_BOTTOM = canvasAdsorptionState4;
        CanvasAdsorptionState[] canvasAdsorptionStateArr = {canvasAdsorptionState, canvasAdsorptionState2, canvasAdsorptionState3, canvasAdsorptionState4};
        $VALUES = canvasAdsorptionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(canvasAdsorptionStateArr);
    }

    public static CanvasAdsorptionState valueOf(String str) {
        return (CanvasAdsorptionState) Enum.valueOf(CanvasAdsorptionState.class, str);
    }

    public CanvasAdsorptionState(String str, int i, int i2) {
        this.value = i2;
    }
}
