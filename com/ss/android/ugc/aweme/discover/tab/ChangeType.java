package com.ss.android.ugc.aweme.discover.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeType[] $VALUES;
    public static final ChangeType CLICK;
    public static final ChangeType COMMEND;
    public static final ChangeType INIT;

    public static EnumEntries<ChangeType> getEntries() {
        return $ENTRIES;
    }

    public static ChangeType[] values() {
        return (ChangeType[]) $VALUES.clone();
    }

    static {
        ChangeType changeType = new ChangeType("INIT", 0);
        INIT = changeType;
        ChangeType changeType2 = new ChangeType("CLICK", 1);
        CLICK = changeType2;
        ChangeType changeType3 = new ChangeType("COMMEND", 2);
        COMMEND = changeType3;
        ChangeType[] changeTypeArr = {changeType, changeType2, changeType3};
        $VALUES = changeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeTypeArr);
    }

    public static ChangeType valueOf(String str) {
        return (ChangeType) Enum.valueOf(ChangeType.class, str);
    }

    public ChangeType(String str, int i) {
    }
}
