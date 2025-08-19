package com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadBubbleDialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadBubbleDialogType[] $VALUES;
    public static final PadBubbleDialogType MULTI;
    public static final PadBubbleDialogType NORMAL;
    public static final PadBubbleDialogType SIMPLE;

    public static EnumEntries<PadBubbleDialogType> getEntries() {
        return $ENTRIES;
    }

    public static PadBubbleDialogType[] values() {
        return (PadBubbleDialogType[]) $VALUES.clone();
    }

    static {
        PadBubbleDialogType padBubbleDialogType = new PadBubbleDialogType("SIMPLE", 0);
        SIMPLE = padBubbleDialogType;
        PadBubbleDialogType padBubbleDialogType2 = new PadBubbleDialogType("NORMAL", 1);
        NORMAL = padBubbleDialogType2;
        PadBubbleDialogType padBubbleDialogType3 = new PadBubbleDialogType("MULTI", 2);
        MULTI = padBubbleDialogType3;
        PadBubbleDialogType[] padBubbleDialogTypeArr = {padBubbleDialogType, padBubbleDialogType2, padBubbleDialogType3};
        $VALUES = padBubbleDialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padBubbleDialogTypeArr);
    }

    public static PadBubbleDialogType valueOf(String str) {
        return (PadBubbleDialogType) Enum.valueOf(PadBubbleDialogType.class, str);
    }

    public PadBubbleDialogType(String str, int i) {
    }
}
