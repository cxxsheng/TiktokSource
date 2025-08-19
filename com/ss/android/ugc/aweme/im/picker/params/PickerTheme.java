package com.ss.android.ugc.aweme.im.picker.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class PickerTheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PickerTheme[] $VALUES;
    public static final PickerTheme AUTO;
    public static final PickerTheme DARK;
    public static final PickerTheme LIGHT;

    public static EnumEntries<PickerTheme> getEntries() {
        return $ENTRIES;
    }

    public static PickerTheme[] values() {
        return (PickerTheme[]) $VALUES.clone();
    }

    static {
        PickerTheme pickerTheme = new PickerTheme("AUTO", 0);
        AUTO = pickerTheme;
        PickerTheme pickerTheme2 = new PickerTheme("LIGHT", 1);
        LIGHT = pickerTheme2;
        PickerTheme pickerTheme3 = new PickerTheme("DARK", 2);
        DARK = pickerTheme3;
        PickerTheme[] pickerThemeArr = {pickerTheme, pickerTheme2, pickerTheme3};
        $VALUES = pickerThemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pickerThemeArr);
    }

    public static PickerTheme valueOf(String str) {
        return (PickerTheme) Enum.valueOf(PickerTheme.class, str);
    }

    public PickerTheme(String str, int i) {
    }
}
