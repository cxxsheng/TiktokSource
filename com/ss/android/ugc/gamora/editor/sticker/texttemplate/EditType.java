package com.ss.android.ugc.gamora.editor.sticker.texttemplate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class EditType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditType[] $VALUES;
    public static final EditType PHOTO;
    public static final EditType VIDEO;

    public static EnumEntries<EditType> getEntries() {
        return $ENTRIES;
    }

    public static EditType[] values() {
        return (EditType[]) $VALUES.clone();
    }

    static {
        EditType editType = new EditType("VIDEO", 0);
        VIDEO = editType;
        EditType editType2 = new EditType("PHOTO", 1);
        PHOTO = editType2;
        EditType[] editTypeArr = {editType, editType2};
        $VALUES = editTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editTypeArr);
    }

    public static EditType valueOf(String str) {
        return (EditType) Enum.valueOf(EditType.class, str);
    }

    public EditType(String str, int i) {
    }
}
