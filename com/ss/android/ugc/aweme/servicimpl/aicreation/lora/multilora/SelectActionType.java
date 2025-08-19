package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class SelectActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectActionType[] $VALUES;
    public static final SelectActionType ADD;
    public static final SelectActionType DELETE;
    public static final SelectActionType UPDATE;

    public static EnumEntries<SelectActionType> getEntries() {
        return $ENTRIES;
    }

    public static SelectActionType[] values() {
        return (SelectActionType[]) $VALUES.clone();
    }

    static {
        SelectActionType selectActionType = new SelectActionType("UPDATE", 0);
        UPDATE = selectActionType;
        SelectActionType selectActionType2 = new SelectActionType("ADD", 1);
        ADD = selectActionType2;
        SelectActionType selectActionType3 = new SelectActionType("DELETE", 2);
        DELETE = selectActionType3;
        SelectActionType[] selectActionTypeArr = {selectActionType, selectActionType2, selectActionType3};
        $VALUES = selectActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectActionTypeArr);
    }

    public static SelectActionType valueOf(String str) {
        return (SelectActionType) Enum.valueOf(SelectActionType.class, str);
    }

    public SelectActionType(String str, int i) {
    }
}
