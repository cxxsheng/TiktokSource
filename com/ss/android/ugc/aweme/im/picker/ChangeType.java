package com.ss.android.ugc.aweme.im.picker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeType[] $VALUES;
    public static final ChangeType BUTTON_STATE;
    public static final ChangeType CHECK_STATE;
    public static final ChangeType ENABLE_STATE;

    public static EnumEntries<ChangeType> getEntries() {
        return $ENTRIES;
    }

    public static ChangeType[] values() {
        return (ChangeType[]) $VALUES.clone();
    }

    static {
        ChangeType changeType = new ChangeType("CHECK_STATE", 0);
        CHECK_STATE = changeType;
        ChangeType changeType2 = new ChangeType("ENABLE_STATE", 1);
        ENABLE_STATE = changeType2;
        ChangeType changeType3 = new ChangeType("BUTTON_STATE", 2);
        BUTTON_STATE = changeType3;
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
