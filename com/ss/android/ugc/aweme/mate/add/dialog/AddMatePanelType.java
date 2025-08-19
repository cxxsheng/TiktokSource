package com.ss.android.ugc.aweme.mate.add.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class AddMatePanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddMatePanelType[] $VALUES;
    public static final AddMatePanelType ADD;
    public static final AddMatePanelType REMARK;

    public static EnumEntries<AddMatePanelType> getEntries() {
        return $ENTRIES;
    }

    public static AddMatePanelType[] values() {
        return (AddMatePanelType[]) $VALUES.clone();
    }

    static {
        AddMatePanelType addMatePanelType = new AddMatePanelType("ADD", 0);
        ADD = addMatePanelType;
        AddMatePanelType addMatePanelType2 = new AddMatePanelType("REMARK", 1);
        REMARK = addMatePanelType2;
        AddMatePanelType[] addMatePanelTypeArr = {addMatePanelType, addMatePanelType2};
        $VALUES = addMatePanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addMatePanelTypeArr);
    }

    public static AddMatePanelType valueOf(String str) {
        return (AddMatePanelType) Enum.valueOf(AddMatePanelType.class, str);
    }

    public AddMatePanelType(String str, int i) {
    }
}
