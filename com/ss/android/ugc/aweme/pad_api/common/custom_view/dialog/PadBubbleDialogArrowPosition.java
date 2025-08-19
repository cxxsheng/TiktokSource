package com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadBubbleDialogArrowPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadBubbleDialogArrowPosition[] $VALUES;
    public static final PadBubbleDialogArrowPosition CENTER;
    public static final PadBubbleDialogArrowPosition END;
    public static final PadBubbleDialogArrowPosition START;

    public static EnumEntries<PadBubbleDialogArrowPosition> getEntries() {
        return $ENTRIES;
    }

    public static PadBubbleDialogArrowPosition[] values() {
        return (PadBubbleDialogArrowPosition[]) $VALUES.clone();
    }

    static {
        PadBubbleDialogArrowPosition padBubbleDialogArrowPosition = new PadBubbleDialogArrowPosition("CENTER", 0);
        CENTER = padBubbleDialogArrowPosition;
        PadBubbleDialogArrowPosition padBubbleDialogArrowPosition2 = new PadBubbleDialogArrowPosition("START", 1);
        START = padBubbleDialogArrowPosition2;
        PadBubbleDialogArrowPosition padBubbleDialogArrowPosition3 = new PadBubbleDialogArrowPosition("END", 2);
        END = padBubbleDialogArrowPosition3;
        PadBubbleDialogArrowPosition[] padBubbleDialogArrowPositionArr = {padBubbleDialogArrowPosition, padBubbleDialogArrowPosition2, padBubbleDialogArrowPosition3};
        $VALUES = padBubbleDialogArrowPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padBubbleDialogArrowPositionArr);
    }

    public static PadBubbleDialogArrowPosition valueOf(String str) {
        return (PadBubbleDialogArrowPosition) Enum.valueOf(PadBubbleDialogArrowPosition.class, str);
    }

    public PadBubbleDialogArrowPosition(String str, int i) {
    }
}
