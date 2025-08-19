package com.bytedance.creativex.recorder.filter.swipe;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchType[] $VALUES;
    public static final SwitchType LEFT;
    public static final SwitchType NONE;
    public static final SwitchType RIGHT;

    public static EnumEntries<SwitchType> getEntries() {
        return $ENTRIES;
    }

    public static SwitchType[] values() {
        return (SwitchType[]) $VALUES.clone();
    }

    static {
        SwitchType switchType = new SwitchType("NONE", 0);
        NONE = switchType;
        SwitchType switchType2 = new SwitchType("LEFT", 1);
        LEFT = switchType2;
        SwitchType switchType3 = new SwitchType("RIGHT", 2);
        RIGHT = switchType3;
        SwitchType[] switchTypeArr = {switchType, switchType2, switchType3};
        $VALUES = switchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchTypeArr);
    }

    public static SwitchType valueOf(String str) {
        return (SwitchType) Enum.valueOf(SwitchType.class, str);
    }

    public SwitchType(String str, int i) {
    }
}
