package com.ss.android.ugc.im.fps;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DropType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DropType[] $VALUES;
    public static final DropType DROP3;
    public static final DropType DROP7;
    public static final DropType NORMAL;

    public static EnumEntries<DropType> getEntries() {
        return $ENTRIES;
    }

    public static DropType[] values() {
        return (DropType[]) $VALUES.clone();
    }

    static {
        DropType dropType = new DropType("NORMAL", 0);
        NORMAL = dropType;
        DropType dropType2 = new DropType("DROP3", 1);
        DROP3 = dropType2;
        DropType dropType3 = new DropType("DROP7", 2);
        DROP7 = dropType3;
        DropType[] dropTypeArr = {dropType, dropType2, dropType3};
        $VALUES = dropTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dropTypeArr);
    }

    public static DropType valueOf(String str) {
        return (DropType) Enum.valueOf(DropType.class, str);
    }

    public DropType(String str, int i) {
    }
}
