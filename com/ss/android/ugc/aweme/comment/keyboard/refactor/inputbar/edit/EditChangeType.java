package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class EditChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditChangeType[] $VALUES;
    public static final EditChangeType INSERT;
    public static final EditChangeType REPLACE;
    public static final EditChangeType SET_TEXT;

    public static EnumEntries<EditChangeType> getEntries() {
        return $ENTRIES;
    }

    public static EditChangeType[] values() {
        return (EditChangeType[]) $VALUES.clone();
    }

    static {
        EditChangeType editChangeType = new EditChangeType("REPLACE", 0);
        REPLACE = editChangeType;
        EditChangeType editChangeType2 = new EditChangeType("INSERT", 1);
        INSERT = editChangeType2;
        EditChangeType editChangeType3 = new EditChangeType("SET_TEXT", 2);
        SET_TEXT = editChangeType3;
        EditChangeType[] editChangeTypeArr = {editChangeType, editChangeType2, editChangeType3};
        $VALUES = editChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editChangeTypeArr);
    }

    public static EditChangeType valueOf(String str) {
        return (EditChangeType) Enum.valueOf(EditChangeType.class, str);
    }

    public EditChangeType(String str, int i) {
    }
}
