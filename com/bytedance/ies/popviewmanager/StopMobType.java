package com.bytedance.ies.popviewmanager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StopMobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StopMobType[] $VALUES;
    public static final StopMobType BEGIN;
    public static final StopMobType END;
    public static final StopMobType KILL_APP;
    public final String value;

    public static EnumEntries<StopMobType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static StopMobType[] values() {
        return (StopMobType[]) $VALUES.clone();
    }

    static {
        StopMobType stopMobType = new StopMobType("BEGIN", 0, "begin");
        BEGIN = stopMobType;
        StopMobType stopMobType2 = new StopMobType("END", 1, "end");
        END = stopMobType2;
        StopMobType stopMobType3 = new StopMobType("KILL_APP", 2, "kill_app");
        KILL_APP = stopMobType3;
        StopMobType[] stopMobTypeArr = {stopMobType, stopMobType2, stopMobType3};
        $VALUES = stopMobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stopMobTypeArr);
    }

    public static StopMobType valueOf(String str) {
        return (StopMobType) Enum.valueOf(StopMobType.class, str);
    }

    public StopMobType(String str, int i, String str2) {
        this.value = str2;
    }
}
