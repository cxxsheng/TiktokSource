package com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadBubbleDialogArrowDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadBubbleDialogArrowDirection[] $VALUES;
    public static final PadBubbleDialogArrowDirection BOTTOM;
    public static final PadBubbleDialogArrowDirection END;
    public static final PadBubbleDialogArrowDirection START;
    public static final PadBubbleDialogArrowDirection TOP;

    public static EnumEntries<PadBubbleDialogArrowDirection> getEntries() {
        return $ENTRIES;
    }

    public static PadBubbleDialogArrowDirection[] values() {
        return (PadBubbleDialogArrowDirection[]) $VALUES.clone();
    }

    static {
        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection = new PadBubbleDialogArrowDirection("TOP", 0);
        TOP = padBubbleDialogArrowDirection;
        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection2 = new PadBubbleDialogArrowDirection("BOTTOM", 1);
        BOTTOM = padBubbleDialogArrowDirection2;
        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection3 = new PadBubbleDialogArrowDirection("START", 2);
        START = padBubbleDialogArrowDirection3;
        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection4 = new PadBubbleDialogArrowDirection("END", 3);
        END = padBubbleDialogArrowDirection4;
        PadBubbleDialogArrowDirection[] padBubbleDialogArrowDirectionArr = {padBubbleDialogArrowDirection, padBubbleDialogArrowDirection2, padBubbleDialogArrowDirection3, padBubbleDialogArrowDirection4};
        $VALUES = padBubbleDialogArrowDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padBubbleDialogArrowDirectionArr);
    }

    public static PadBubbleDialogArrowDirection valueOf(String str) {
        return (PadBubbleDialogArrowDirection) Enum.valueOf(PadBubbleDialogArrowDirection.class, str);
    }

    public PadBubbleDialogArrowDirection(String str, int i) {
    }
}
