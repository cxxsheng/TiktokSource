package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C2131508Go;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class StartType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StartType[] $VALUES;
    public static final C2131508Go Companion;
    public static final StartType START_AGAIN;
    public static final StartType START_WITH_SWITCH_SCENE;
    public static final StartType UNKNOWN;
    public final int value;

    public static EnumEntries<StartType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StartType[] values() {
        return (StartType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.08Go] */
    static {
        StartType startType = new StartType("UNKNOWN", 0, 0);
        UNKNOWN = startType;
        StartType startType2 = new StartType("START_AGAIN", 1, 1);
        START_AGAIN = startType2;
        StartType startType3 = new StartType("START_WITH_SWITCH_SCENE", 2, 100);
        START_WITH_SWITCH_SCENE = startType3;
        StartType[] startTypeArr = {startType, startType2, startType3};
        $VALUES = startTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(startTypeArr);
        Companion = new Object() { // from class: X.08Go
        };
    }

    public static StartType valueOf(String str) {
        return (StartType) Enum.valueOf(StartType.class, str);
    }

    public StartType(String str, int i, int i2) {
        this.value = i2;
    }
}
