package com.ss.android.ugc.aweme.challenge.pageparam;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType TYPE_HIDE;
    public static final ButtonType TYPE_LIVE;
    public static final ButtonType TYPE_NORMAL;
    public static final ButtonType TYPE_TRANSFORM;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("TYPE_NORMAL", 0);
        TYPE_NORMAL = buttonType;
        ButtonType buttonType2 = new ButtonType("TYPE_LIVE", 1);
        TYPE_LIVE = buttonType2;
        ButtonType buttonType3 = new ButtonType("TYPE_TRANSFORM", 2);
        TYPE_TRANSFORM = buttonType3;
        ButtonType buttonType4 = new ButtonType("TYPE_HIDE", 3);
        TYPE_HIDE = buttonType4;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3, buttonType4};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(String str, int i) {
    }
}
