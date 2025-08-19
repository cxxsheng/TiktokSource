package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogType[] $VALUES;
    public static final DialogType DEFAULT;
    public static final DialogType FORCE_OLD;
    public final int type;

    public static EnumEntries<DialogType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DialogType[] values() {
        return (DialogType[]) $VALUES.clone();
    }

    static {
        DialogType dialogType = new DialogType("DEFAULT", 0, 0);
        DEFAULT = dialogType;
        DialogType dialogType2 = new DialogType("FORCE_OLD", 1, 1);
        FORCE_OLD = dialogType2;
        DialogType[] dialogTypeArr = {dialogType, dialogType2};
        $VALUES = dialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogTypeArr);
    }

    public static DialogType valueOf(String str) {
        return (DialogType) Enum.valueOf(DialogType.class, str);
    }

    public DialogType(String str, int i, int i2) {
        this.type = i2;
    }
}
