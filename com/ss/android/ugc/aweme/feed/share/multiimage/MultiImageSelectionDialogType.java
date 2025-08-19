package com.ss.android.ugc.aweme.feed.share.multiimage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MultiImageSelectionDialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiImageSelectionDialogType[] $VALUES;
    public static final MultiImageSelectionDialogType COLLECT_TO_EMOJI;
    public static final MultiImageSelectionDialogType SAVE;

    public static EnumEntries<MultiImageSelectionDialogType> getEntries() {
        return $ENTRIES;
    }

    public static MultiImageSelectionDialogType[] values() {
        return (MultiImageSelectionDialogType[]) $VALUES.clone();
    }

    static {
        MultiImageSelectionDialogType multiImageSelectionDialogType = new MultiImageSelectionDialogType("SAVE", 0);
        SAVE = multiImageSelectionDialogType;
        MultiImageSelectionDialogType multiImageSelectionDialogType2 = new MultiImageSelectionDialogType("COLLECT_TO_EMOJI", 1);
        COLLECT_TO_EMOJI = multiImageSelectionDialogType2;
        MultiImageSelectionDialogType[] multiImageSelectionDialogTypeArr = {multiImageSelectionDialogType, multiImageSelectionDialogType2};
        $VALUES = multiImageSelectionDialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiImageSelectionDialogTypeArr);
    }

    public static MultiImageSelectionDialogType valueOf(String str) {
        return (MultiImageSelectionDialogType) Enum.valueOf(MultiImageSelectionDialogType.class, str);
    }

    public MultiImageSelectionDialogType(String str, int i) {
    }
}
