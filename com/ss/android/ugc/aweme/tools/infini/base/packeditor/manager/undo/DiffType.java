package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class DiffType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiffType[] $VALUES;
    public static final DiffType ADD;
    public static final DiffType DELETE;
    public static final DiffType UPDATE;

    public static EnumEntries<DiffType> getEntries() {
        return $ENTRIES;
    }

    public static DiffType[] values() {
        return (DiffType[]) $VALUES.clone();
    }

    static {
        DiffType diffType = new DiffType("UPDATE", 0);
        UPDATE = diffType;
        DiffType diffType2 = new DiffType("ADD", 1);
        ADD = diffType2;
        DiffType diffType3 = new DiffType("DELETE", 2);
        DELETE = diffType3;
        DiffType[] diffTypeArr = {diffType, diffType2, diffType3};
        $VALUES = diffTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diffTypeArr);
    }

    public static DiffType valueOf(String str) {
        return (DiffType) Enum.valueOf(DiffType.class, str);
    }

    public DiffType(String str, int i) {
    }
}
