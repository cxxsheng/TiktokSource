package com.bytedance.android.shopping.store.home.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ChangeStateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChangeStateType[] $VALUES;
    public static final ChangeStateType AUTO;
    public static final ChangeStateType HAND;

    public static EnumEntries<ChangeStateType> getEntries() {
        return $ENTRIES;
    }

    public static ChangeStateType[] values() {
        return (ChangeStateType[]) $VALUES.clone();
    }

    static {
        ChangeStateType changeStateType = new ChangeStateType("AUTO", 0);
        AUTO = changeStateType;
        ChangeStateType changeStateType2 = new ChangeStateType("HAND", 1);
        HAND = changeStateType2;
        ChangeStateType[] changeStateTypeArr = {changeStateType, changeStateType2};
        $VALUES = changeStateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(changeStateTypeArr);
    }

    public static ChangeStateType valueOf(String str) {
        return (ChangeStateType) Enum.valueOf(ChangeStateType.class, str);
    }

    public ChangeStateType(String str, int i) {
    }
}
