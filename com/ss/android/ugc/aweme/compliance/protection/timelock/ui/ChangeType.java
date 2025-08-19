package com.ss.android.ugc.aweme.compliance.protection.timelock.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class ChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeType[] $VALUES;
    public static final ChangeType Close;
    public static final ChangeType ModifyPwd;
    public static final ChangeType Open;
    public static final ChangeType UnKnow;

    public static EnumEntries<ChangeType> getEntries() {
        return $ENTRIES;
    }

    public static ChangeType[] values() {
        return (ChangeType[]) $VALUES.clone();
    }

    static {
        ChangeType changeType = new ChangeType("UnKnow", 0);
        UnKnow = changeType;
        ChangeType changeType2 = new ChangeType("Open", 1);
        Open = changeType2;
        ChangeType changeType3 = new ChangeType("Close", 2);
        Close = changeType3;
        ChangeType changeType4 = new ChangeType("ModifyPwd", 3);
        ModifyPwd = changeType4;
        ChangeType[] changeTypeArr = {changeType, changeType2, changeType3, changeType4};
        $VALUES = changeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeTypeArr);
    }

    public static ChangeType valueOf(String str) {
        return (ChangeType) Enum.valueOf(ChangeType.class, str);
    }

    public ChangeType(String str, int i) {
    }
}
