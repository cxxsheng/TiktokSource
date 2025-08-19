package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class DialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogType[] $VALUES;
    public static final DialogType CLEAR_CONFIRM;
    public static final DialogType COMMIT;
    public static final DialogType LEAVE_CONFIRM;
    public static final DialogType NONE;

    public static EnumEntries<DialogType> getEntries() {
        return $ENTRIES;
    }

    public static DialogType[] values() {
        return (DialogType[]) $VALUES.clone();
    }

    static {
        DialogType dialogType = new DialogType("NONE", 0);
        NONE = dialogType;
        DialogType dialogType2 = new DialogType("LEAVE_CONFIRM", 1);
        LEAVE_CONFIRM = dialogType2;
        DialogType dialogType3 = new DialogType("CLEAR_CONFIRM", 2);
        CLEAR_CONFIRM = dialogType3;
        DialogType dialogType4 = new DialogType("COMMIT", 3);
        COMMIT = dialogType4;
        DialogType[] dialogTypeArr = {dialogType, dialogType2, dialogType3, dialogType4};
        $VALUES = dialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogTypeArr);
    }

    public static DialogType valueOf(String str) {
        return (DialogType) Enum.valueOf(DialogType.class, str);
    }

    public DialogType(String str, int i) {
    }
}
