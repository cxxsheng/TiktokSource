package com.ss.android.ugc.aweme.teen.api.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class DialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogType[] $VALUES;
    public static final DialogType BOTTOM_SHEET;
    public static final DialogType CANCELABLE_PROGRESS_DIALOG;
    public static final DialogType DMT_DIALOG;
    public static final DialogType INTERNAL_ALERT;

    public static EnumEntries<DialogType> getEntries() {
        return $ENTRIES;
    }

    public static DialogType[] values() {
        return (DialogType[]) $VALUES.clone();
    }

    static {
        DialogType dialogType = new DialogType("BOTTOM_SHEET", 0);
        BOTTOM_SHEET = dialogType;
        DialogType dialogType2 = new DialogType("INTERNAL_ALERT", 1);
        INTERNAL_ALERT = dialogType2;
        DialogType dialogType3 = new DialogType("DMT_DIALOG", 2);
        DMT_DIALOG = dialogType3;
        DialogType dialogType4 = new DialogType("CANCELABLE_PROGRESS_DIALOG", 3);
        CANCELABLE_PROGRESS_DIALOG = dialogType4;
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
