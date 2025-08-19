package com.ss.android.ugc.aweme.socialrelation.relation.mate.operate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AddMateActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddMateActionType[] $VALUES;
    public static final AddMateActionType ADD;
    public static final AddMateActionType DEFAULT;
    public static final AddMateActionType PASS;
    public final int value;

    public static EnumEntries<AddMateActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AddMateActionType[] values() {
        return (AddMateActionType[]) $VALUES.clone();
    }

    static {
        AddMateActionType addMateActionType = new AddMateActionType("DEFAULT", 0, 0);
        DEFAULT = addMateActionType;
        AddMateActionType addMateActionType2 = new AddMateActionType("ADD", 1, 1);
        ADD = addMateActionType2;
        AddMateActionType addMateActionType3 = new AddMateActionType("PASS", 2, 2);
        PASS = addMateActionType3;
        AddMateActionType[] addMateActionTypeArr = {addMateActionType, addMateActionType2, addMateActionType3};
        $VALUES = addMateActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addMateActionTypeArr);
    }

    public static AddMateActionType valueOf(String str) {
        return (AddMateActionType) Enum.valueOf(AddMateActionType.class, str);
    }

    public AddMateActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
