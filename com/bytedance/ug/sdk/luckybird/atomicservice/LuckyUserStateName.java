package com.bytedance.ug.sdk.luckybird.atomicservice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LuckyUserStateName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LuckyUserStateName[] $VALUES;
    public static final LuckyUserStateName BASIC_MODE;
    public static final LuckyUserStateName LOGIN;
    public static final LuckyUserStateName TEEN_MODE;

    public static EnumEntries<LuckyUserStateName> getEntries() {
        return $ENTRIES;
    }

    public static LuckyUserStateName[] values() {
        return (LuckyUserStateName[]) $VALUES.clone();
    }

    static {
        LuckyUserStateName luckyUserStateName = new LuckyUserStateName("LOGIN", 0);
        LOGIN = luckyUserStateName;
        LuckyUserStateName luckyUserStateName2 = new LuckyUserStateName("TEEN_MODE", 1);
        TEEN_MODE = luckyUserStateName2;
        LuckyUserStateName luckyUserStateName3 = new LuckyUserStateName("BASIC_MODE", 2);
        BASIC_MODE = luckyUserStateName3;
        LuckyUserStateName[] luckyUserStateNameArr = {luckyUserStateName, luckyUserStateName2, luckyUserStateName3};
        $VALUES = luckyUserStateNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(luckyUserStateNameArr);
    }

    public static LuckyUserStateName valueOf(String str) {
        return (LuckyUserStateName) Enum.valueOf(LuckyUserStateName.class, str);
    }

    public LuckyUserStateName(String str, int i) {
    }
}
