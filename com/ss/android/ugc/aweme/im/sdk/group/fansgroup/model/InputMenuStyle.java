package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class InputMenuStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputMenuStyle[] $VALUES;
    public static final InputMenuStyle SHOW_INPUT_CAN_SWITCH_MENU;
    public static final InputMenuStyle SHOW_INPUT_NOT_EMOJI_VOICE;
    public static final InputMenuStyle SHOW_INPUT_NOT_USE_MENU;
    public static final InputMenuStyle SHOW_MENU_CAN_SWITCH_INPUT;
    public static final InputMenuStyle SHOW_MENU_NOT_SWITCH_INPUT;
    public final int style;

    public static EnumEntries<InputMenuStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static InputMenuStyle[] values() {
        return (InputMenuStyle[]) $VALUES.clone();
    }

    static {
        InputMenuStyle inputMenuStyle = new InputMenuStyle("SHOW_INPUT_CAN_SWITCH_MENU", 0, 1);
        SHOW_INPUT_CAN_SWITCH_MENU = inputMenuStyle;
        InputMenuStyle inputMenuStyle2 = new InputMenuStyle("SHOW_MENU_CAN_SWITCH_INPUT", 1, 2);
        SHOW_MENU_CAN_SWITCH_INPUT = inputMenuStyle2;
        InputMenuStyle inputMenuStyle3 = new InputMenuStyle("SHOW_MENU_NOT_SWITCH_INPUT", 2, 3);
        SHOW_MENU_NOT_SWITCH_INPUT = inputMenuStyle3;
        InputMenuStyle inputMenuStyle4 = new InputMenuStyle("SHOW_INPUT_NOT_USE_MENU", 3, 4);
        SHOW_INPUT_NOT_USE_MENU = inputMenuStyle4;
        InputMenuStyle inputMenuStyle5 = new InputMenuStyle("SHOW_INPUT_NOT_EMOJI_VOICE", 4, 5);
        SHOW_INPUT_NOT_EMOJI_VOICE = inputMenuStyle5;
        InputMenuStyle[] inputMenuStyleArr = {inputMenuStyle, inputMenuStyle2, inputMenuStyle3, inputMenuStyle4, inputMenuStyle5};
        $VALUES = inputMenuStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputMenuStyleArr);
    }

    public static InputMenuStyle valueOf(String str) {
        return (InputMenuStyle) Enum.valueOf(InputMenuStyle.class, str);
    }

    public InputMenuStyle(String str, int i, int i2) {
        this.style = i2;
    }
}
