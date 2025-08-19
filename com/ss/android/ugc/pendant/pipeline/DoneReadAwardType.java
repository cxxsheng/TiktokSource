package com.ss.android.ugc.pendant.pipeline;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DoneReadAwardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DoneReadAwardType[] $VALUES;
    public static final DoneReadAwardType ENHANCE;
    public static final DoneReadAwardType NORMAL;

    public static EnumEntries<DoneReadAwardType> getEntries() {
        return $ENTRIES;
    }

    public static DoneReadAwardType[] values() {
        return (DoneReadAwardType[]) $VALUES.clone();
    }

    static {
        DoneReadAwardType doneReadAwardType = new DoneReadAwardType("NORMAL", 0);
        NORMAL = doneReadAwardType;
        DoneReadAwardType doneReadAwardType2 = new DoneReadAwardType("ENHANCE", 1);
        ENHANCE = doneReadAwardType2;
        DoneReadAwardType[] doneReadAwardTypeArr = {doneReadAwardType, doneReadAwardType2};
        $VALUES = doneReadAwardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(doneReadAwardTypeArr);
    }

    public static DoneReadAwardType valueOf(String str) {
        return (DoneReadAwardType) Enum.valueOf(DoneReadAwardType.class, str);
    }

    public DoneReadAwardType(String str, int i) {
    }
}
