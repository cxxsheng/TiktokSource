package com.bytedance.creativex.recorder.filter.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SwitchDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchDirection[] $VALUES;
    public static final SwitchDirection LEFT_TO_RIGHT;
    public static final SwitchDirection RIGHT_TO_LEFT;

    public static EnumEntries<SwitchDirection> getEntries() {
        return $ENTRIES;
    }

    public static SwitchDirection[] values() {
        return (SwitchDirection[]) $VALUES.clone();
    }

    static {
        SwitchDirection switchDirection = new SwitchDirection("LEFT_TO_RIGHT", 0);
        LEFT_TO_RIGHT = switchDirection;
        SwitchDirection switchDirection2 = new SwitchDirection("RIGHT_TO_LEFT", 1);
        RIGHT_TO_LEFT = switchDirection2;
        SwitchDirection[] switchDirectionArr = {switchDirection, switchDirection2};
        $VALUES = switchDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchDirectionArr);
    }

    public static SwitchDirection valueOf(String str) {
        return (SwitchDirection) Enum.valueOf(SwitchDirection.class, str);
    }

    public SwitchDirection(String str, int i) {
    }
}
