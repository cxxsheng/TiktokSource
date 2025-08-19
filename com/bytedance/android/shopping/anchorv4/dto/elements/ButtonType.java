package com.bytedance.android.shopping.anchorv4.dto.elements;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType BOTTOM;
    public static final ButtonType LEFT;
    public static final ButtonType RIGHT;
    public static final ButtonType TOP;
    public final Integer type;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public final Integer getType() {
        return this.type;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType(0, 0, "LEFT");
        LEFT = buttonType;
        ButtonType buttonType2 = new ButtonType(1, 1, "TOP");
        TOP = buttonType2;
        ButtonType buttonType3 = new ButtonType(2, 2, "RIGHT");
        RIGHT = buttonType3;
        ButtonType buttonType4 = new ButtonType(3, 3, "BOTTOM");
        BOTTOM = buttonType4;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3, buttonType4};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(int i, Integer num, String str) {
        this.type = num;
    }
}
