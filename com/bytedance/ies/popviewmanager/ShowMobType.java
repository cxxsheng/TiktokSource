package com.bytedance.ies.popviewmanager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShowMobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowMobType[] $VALUES;
    public static final ShowMobType BEGIN;
    public static final ShowMobType END;
    public static final ShowMobType FAIL;
    public static final ShowMobType FAST_FAIL;
    public static final ShowMobType KILL_APP;
    public final String value;

    public static EnumEntries<ShowMobType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ShowMobType[] values() {
        return (ShowMobType[]) $VALUES.clone();
    }

    static {
        ShowMobType showMobType = new ShowMobType("BEGIN", 0, "begin");
        BEGIN = showMobType;
        ShowMobType showMobType2 = new ShowMobType("END", 1, "end");
        END = showMobType2;
        ShowMobType showMobType3 = new ShowMobType("FAIL", 2, "fail");
        FAIL = showMobType3;
        ShowMobType showMobType4 = new ShowMobType("FAST_FAIL", 3, "fast_fail");
        FAST_FAIL = showMobType4;
        ShowMobType showMobType5 = new ShowMobType("KILL_APP", 4, "kill_app");
        KILL_APP = showMobType5;
        ShowMobType[] showMobTypeArr = {showMobType, showMobType2, showMobType3, showMobType4, showMobType5};
        $VALUES = showMobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showMobTypeArr);
    }

    public static ShowMobType valueOf(String str) {
        return (ShowMobType) Enum.valueOf(ShowMobType.class, str);
    }

    public ShowMobType(String str, int i, String str2) {
        this.value = str2;
    }
}
