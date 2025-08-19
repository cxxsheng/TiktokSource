package com.ss.android.ugc.aweme.playlet.feed.bottom;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType SUB_CONTENT_BUTTON;
    public static final ButtonType TAIL_BUTTON;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("SUB_CONTENT_BUTTON", 0);
        SUB_CONTENT_BUTTON = buttonType;
        ButtonType buttonType2 = new ButtonType("TAIL_BUTTON", 1);
        TAIL_BUTTON = buttonType2;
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
