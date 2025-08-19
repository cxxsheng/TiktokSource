package com.bytedance.android.xr.fusion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DismissType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DismissType[] $VALUES;
    public static final DismissType CANCEL;
    public static final DismissType CONFIRM;
    public static final DismissType DEFAULT;
    public static final DismissType DESTROY;
    public static final DismissType PASSIVE;

    public static EnumEntries<DismissType> getEntries() {
        return $ENTRIES;
    }

    public static DismissType[] values() {
        return (DismissType[]) $VALUES.clone();
    }

    static {
        DismissType dismissType = new DismissType("DEFAULT", 0);
        DEFAULT = dismissType;
        DismissType dismissType2 = new DismissType("CANCEL", 1);
        CANCEL = dismissType2;
        DismissType dismissType3 = new DismissType("CONFIRM", 2);
        CONFIRM = dismissType3;
        DismissType dismissType4 = new DismissType("PASSIVE", 3);
        PASSIVE = dismissType4;
        DismissType dismissType5 = new DismissType("DESTROY", 4);
        DESTROY = dismissType5;
        DismissType[] dismissTypeArr = {dismissType, dismissType2, dismissType3, dismissType4, dismissType5};
        $VALUES = dismissTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dismissTypeArr);
    }

    public static DismissType valueOf(String str) {
        return (DismissType) Enum.valueOf(DismissType.class, str);
    }

    public DismissType(String str, int i) {
    }
}
