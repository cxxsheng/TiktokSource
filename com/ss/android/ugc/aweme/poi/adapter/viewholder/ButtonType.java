package com.ss.android.ugc.aweme.poi.adapter.viewholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType HIGHLIGHT;
    public static final ButtonType NORMAL;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("NORMAL", 0);
        NORMAL = buttonType;
        ButtonType buttonType2 = new ButtonType("HIGHLIGHT", 1);
        HIGHLIGHT = buttonType2;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(String str, int i) {
    }
}
