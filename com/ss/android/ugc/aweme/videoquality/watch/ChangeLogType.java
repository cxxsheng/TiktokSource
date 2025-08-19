package com.ss.android.ugc.aweme.videoquality.watch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ChangeLogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeLogType[] $VALUES;
    public static final ChangeLogType business;
    public static final ChangeLogType nle;
    public static final ChangeLogType ve;

    public static EnumEntries<ChangeLogType> getEntries() {
        return $ENTRIES;
    }

    public static ChangeLogType[] values() {
        return (ChangeLogType[]) $VALUES.clone();
    }

    static {
        ChangeLogType changeLogType = new ChangeLogType("ve", 0);
        ve = changeLogType;
        ChangeLogType changeLogType2 = new ChangeLogType("nle", 1);
        nle = changeLogType2;
        ChangeLogType changeLogType3 = new ChangeLogType("business", 2);
        business = changeLogType3;
        ChangeLogType[] changeLogTypeArr = {changeLogType, changeLogType2, changeLogType3};
        $VALUES = changeLogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeLogTypeArr);
    }

    public static ChangeLogType valueOf(String str) {
        return (ChangeLogType) Enum.valueOf(ChangeLogType.class, str);
    }

    public ChangeLogType(String str, int i) {
    }
}
