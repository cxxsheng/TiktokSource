package com.ss.android.ugc.aweme.detail.pocket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PocketPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PocketPageType[] $VALUES;
    public static final PocketPageType POCKET_DETAIL;
    public static final PocketPageType POCKET_DIALOG;
    public static final PocketPageType UNKNOWN;

    public static EnumEntries<PocketPageType> getEntries() {
        return $ENTRIES;
    }

    public static PocketPageType[] values() {
        return (PocketPageType[]) $VALUES.clone();
    }

    static {
        PocketPageType pocketPageType = new PocketPageType("POCKET_DIALOG", 0);
        POCKET_DIALOG = pocketPageType;
        PocketPageType pocketPageType2 = new PocketPageType("POCKET_DETAIL", 1);
        POCKET_DETAIL = pocketPageType2;
        PocketPageType pocketPageType3 = new PocketPageType("UNKNOWN", 2);
        UNKNOWN = pocketPageType3;
        PocketPageType[] pocketPageTypeArr = {pocketPageType, pocketPageType2, pocketPageType3};
        $VALUES = pocketPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pocketPageTypeArr);
    }

    public static PocketPageType valueOf(String str) {
        return (PocketPageType) Enum.valueOf(PocketPageType.class, str);
    }

    public PocketPageType(String str, int i) {
    }
}
