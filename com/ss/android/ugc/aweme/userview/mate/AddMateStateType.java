package com.ss.android.ugc.aweme.userview.mate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class AddMateStateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddMateStateType[] $VALUES;
    public static final AddMateStateType DEFAULT;
    public static final AddMateStateType FORWARD_APPLIED;
    public static final AddMateStateType IS_FORWARD_CF;
    public static final AddMateStateType IS_MATE;
    public static final AddMateStateType NO_RELATION;
    public static final AddMateStateType REVERSE_APPLIED;

    public static EnumEntries<AddMateStateType> getEntries() {
        return $ENTRIES;
    }

    public static AddMateStateType[] values() {
        return (AddMateStateType[]) $VALUES.clone();
    }

    static {
        AddMateStateType addMateStateType = new AddMateStateType("DEFAULT", 0);
        DEFAULT = addMateStateType;
        AddMateStateType addMateStateType2 = new AddMateStateType("NO_RELATION", 1);
        NO_RELATION = addMateStateType2;
        AddMateStateType addMateStateType3 = new AddMateStateType("REVERSE_APPLIED", 2);
        REVERSE_APPLIED = addMateStateType3;
        AddMateStateType addMateStateType4 = new AddMateStateType("FORWARD_APPLIED", 3);
        FORWARD_APPLIED = addMateStateType4;
        AddMateStateType addMateStateType5 = new AddMateStateType("IS_MATE", 4);
        IS_MATE = addMateStateType5;
        AddMateStateType addMateStateType6 = new AddMateStateType("IS_FORWARD_CF", 5);
        IS_FORWARD_CF = addMateStateType6;
        AddMateStateType[] addMateStateTypeArr = {addMateStateType, addMateStateType2, addMateStateType3, addMateStateType4, addMateStateType5, addMateStateType6};
        $VALUES = addMateStateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addMateStateTypeArr);
    }

    public static AddMateStateType valueOf(String str) {
        return (AddMateStateType) Enum.valueOf(AddMateStateType.class, str);
    }

    public AddMateStateType(String str, int i) {
    }
}
