package com.ss.android.ugc.aweme.following.fans;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class FansToolsEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansToolsEntry[] $VALUES;
    public static final FansToolsEntry HOMEPAGE_FOLLOW;
    public static final FansToolsEntry INNER_MESSAGE;
    public static final FansToolsEntry MESSAGE_FANS;
    public static final FansToolsEntry PERSONAL_FANS;
    public static final FansToolsEntry PROFILE_BOTTOM_BAR;
    public static final FansToolsEntry PROFILE_CARD;
    public static final FansToolsEntry PROFILE_SHARE_BUTTON;

    public static EnumEntries<FansToolsEntry> getEntries() {
        return $ENTRIES;
    }

    public static FansToolsEntry[] values() {
        return (FansToolsEntry[]) $VALUES.clone();
    }

    static {
        FansToolsEntry fansToolsEntry = new FansToolsEntry("PROFILE_CARD", 0);
        PROFILE_CARD = fansToolsEntry;
        FansToolsEntry fansToolsEntry2 = new FansToolsEntry("PROFILE_SHARE_BUTTON", 1);
        PROFILE_SHARE_BUTTON = fansToolsEntry2;
        FansToolsEntry fansToolsEntry3 = new FansToolsEntry("PERSONAL_FANS", 2);
        PERSONAL_FANS = fansToolsEntry3;
        FansToolsEntry fansToolsEntry4 = new FansToolsEntry("MESSAGE_FANS", 3);
        MESSAGE_FANS = fansToolsEntry4;
        FansToolsEntry fansToolsEntry5 = new FansToolsEntry("INNER_MESSAGE", 4);
        INNER_MESSAGE = fansToolsEntry5;
        FansToolsEntry fansToolsEntry6 = new FansToolsEntry("HOMEPAGE_FOLLOW", 5);
        HOMEPAGE_FOLLOW = fansToolsEntry6;
        FansToolsEntry fansToolsEntry7 = new FansToolsEntry("PROFILE_BOTTOM_BAR", 6);
        PROFILE_BOTTOM_BAR = fansToolsEntry7;
        FansToolsEntry[] fansToolsEntryArr = {fansToolsEntry, fansToolsEntry2, fansToolsEntry3, fansToolsEntry4, fansToolsEntry5, fansToolsEntry6, fansToolsEntry7};
        $VALUES = fansToolsEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansToolsEntryArr);
    }

    public static FansToolsEntry valueOf(String str) {
        return (FansToolsEntry) Enum.valueOf(FansToolsEntry.class, str);
    }

    public FansToolsEntry(String str, int i) {
    }
}
