package com.ss.android.ugc.aweme.common.follow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class AddButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddButtonType[] $VALUES;
    public static final AddButtonType ADD_BUTTON_UNKNOWN;
    public static final AddButtonType ADD_FOLLOW;
    public static final AddButtonType ADD_FRIEND;
    public final int type;

    public static EnumEntries<AddButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AddButtonType[] values() {
        return (AddButtonType[]) $VALUES.clone();
    }

    static {
        AddButtonType addButtonType = new AddButtonType("ADD_BUTTON_UNKNOWN", 0, 0);
        ADD_BUTTON_UNKNOWN = addButtonType;
        AddButtonType addButtonType2 = new AddButtonType("ADD_FOLLOW", 1, 1);
        ADD_FOLLOW = addButtonType2;
        AddButtonType addButtonType3 = new AddButtonType("ADD_FRIEND", 2, 2);
        ADD_FRIEND = addButtonType3;
        AddButtonType[] addButtonTypeArr = {addButtonType, addButtonType2, addButtonType3};
        $VALUES = addButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addButtonTypeArr);
    }

    public static AddButtonType valueOf(String str) {
        return (AddButtonType) Enum.valueOf(AddButtonType.class, str);
    }

    public AddButtonType(String str, int i, int i2) {
        this.type = i2;
    }
}
