package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class SwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchType[] $VALUES;
    public static final SwitchType DISABLE_ADV;
    public static final SwitchType DISABLE_HUFEN;
    public static final SwitchType NONE;

    public static EnumEntries<SwitchType> getEntries() {
        return $ENTRIES;
    }

    public static SwitchType[] values() {
        return (SwitchType[]) $VALUES.clone();
    }

    static {
        SwitchType switchType = new SwitchType("NONE", 0);
        NONE = switchType;
        SwitchType switchType2 = new SwitchType("DISABLE_ADV", 1);
        DISABLE_ADV = switchType2;
        SwitchType switchType3 = new SwitchType("DISABLE_HUFEN", 2);
        DISABLE_HUFEN = switchType3;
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
