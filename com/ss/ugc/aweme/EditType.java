package com.ss.ugc.aweme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EditType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditType[] $VALUES;
    public static final EditType EDIT_TYPE_IMAGE;
    public static final EditType EDIT_TYPE_TEXT;
    public static final EditType EDIT_TYPE_VIDEO;
    public final int value;

    public static EnumEntries<EditType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EditType[] values() {
        return (EditType[]) $VALUES.clone();
    }

    static {
        EditType editType = new EditType("EDIT_TYPE_VIDEO", 0, 0);
        EDIT_TYPE_VIDEO = editType;
        EditType editType2 = new EditType("EDIT_TYPE_IMAGE", 1, 1);
        EDIT_TYPE_IMAGE = editType2;
        EditType editType3 = new EditType("EDIT_TYPE_TEXT", 2, 2);
        EDIT_TYPE_TEXT = editType3;
        EditType[] editTypeArr = {editType, editType2, editType3};
        $VALUES = editTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editTypeArr);
    }

    public static EditType valueOf(String str) {
        return (EditType) Enum.valueOf(EditType.class, str);
    }

    public EditType(String str, int i, int i2) {
        this.value = i2;
    }
}
