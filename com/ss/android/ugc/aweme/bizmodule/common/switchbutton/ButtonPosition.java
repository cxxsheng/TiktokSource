package com.ss.android.ugc.aweme.bizmodule.common.switchbutton;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ButtonPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonPosition[] $VALUES;
    public static final ButtonPosition BOTTOM;
    public static final ButtonPosition BOTTOM_RIGHT;
    public final String mobStr;

    public static EnumEntries<ButtonPosition> getEntries() {
        return $ENTRIES;
    }

    public final String getMobStr() {
        return this.mobStr;
    }

    public static ButtonPosition[] values() {
        return (ButtonPosition[]) $VALUES.clone();
    }

    static {
        ButtonPosition buttonPosition = new ButtonPosition("BOTTOM_RIGHT", 0, "bottom_right");
        BOTTOM_RIGHT = buttonPosition;
        ButtonPosition buttonPosition2 = new ButtonPosition("BOTTOM", 1, "bottom");
        BOTTOM = buttonPosition2;
        ButtonPosition[] buttonPositionArr = {buttonPosition, buttonPosition2};
        $VALUES = buttonPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonPositionArr);
    }

    public static ButtonPosition valueOf(String str) {
        return (ButtonPosition) Enum.valueOf(ButtonPosition.class, str);
    }

    public ButtonPosition(String str, int i, String str2) {
        this.mobStr = str2;
    }
}
