package com.ss.android.ugc.aweme.detail.pocket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PocketDialogShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PocketDialogShowType[] $VALUES;
    public static final PocketDialogShowType AUTO;
    public static final PocketDialogShowType BY_HAND;

    public static EnumEntries<PocketDialogShowType> getEntries() {
        return $ENTRIES;
    }

    public static PocketDialogShowType[] values() {
        return (PocketDialogShowType[]) $VALUES.clone();
    }

    static {
        PocketDialogShowType pocketDialogShowType = new PocketDialogShowType("AUTO", 0);
        AUTO = pocketDialogShowType;
        PocketDialogShowType pocketDialogShowType2 = new PocketDialogShowType("BY_HAND", 1);
        BY_HAND = pocketDialogShowType2;
        PocketDialogShowType[] pocketDialogShowTypeArr = {pocketDialogShowType, pocketDialogShowType2};
        $VALUES = pocketDialogShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pocketDialogShowTypeArr);
    }

    public static PocketDialogShowType valueOf(String str) {
        return (PocketDialogShowType) Enum.valueOf(PocketDialogShowType.class, str);
    }

    public PocketDialogShowType(String str, int i) {
    }
}
