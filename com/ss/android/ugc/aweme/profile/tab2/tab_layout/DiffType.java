package com.ss.android.ugc.aweme.profile.tab2.tab_layout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class DiffType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiffType[] $VALUES;
    public static final DiffType Added;
    public static final DiffType Changed;
    public static final DiffType Deleted;
    public static final DiffType UnChanged;

    public static EnumEntries<DiffType> getEntries() {
        return $ENTRIES;
    }

    public static DiffType[] values() {
        return (DiffType[]) $VALUES.clone();
    }

    static {
        DiffType diffType = new DiffType("UnChanged", 0);
        UnChanged = diffType;
        DiffType diffType2 = new DiffType("Changed", 1);
        Changed = diffType2;
        DiffType diffType3 = new DiffType("Added", 2);
        Added = diffType3;
        DiffType diffType4 = new DiffType("Deleted", 3);
        Deleted = diffType4;
        DiffType[] diffTypeArr = {diffType, diffType2, diffType3, diffType4};
        $VALUES = diffTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diffTypeArr);
    }

    public static DiffType valueOf(String str) {
        return (DiffType) Enum.valueOf(DiffType.class, str);
    }

    public DiffType(String str, int i) {
    }
}
