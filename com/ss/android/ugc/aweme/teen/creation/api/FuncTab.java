package com.ss.android.ugc.aweme.teen.creation.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class FuncTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FuncTab[] $VALUES;
    public static final FuncTab ARTab;
    public static final FuncTab RecordTab;
    public static final FuncTab ScanTab;

    public static EnumEntries<FuncTab> getEntries() {
        return $ENTRIES;
    }

    public static FuncTab[] values() {
        return (FuncTab[]) $VALUES.clone();
    }

    static {
        FuncTab funcTab = new FuncTab("RecordTab", 0);
        RecordTab = funcTab;
        FuncTab funcTab2 = new FuncTab("ScanTab", 1);
        ScanTab = funcTab2;
        FuncTab funcTab3 = new FuncTab("ARTab", 2);
        ARTab = funcTab3;
        FuncTab[] funcTabArr = {funcTab, funcTab2, funcTab3};
        $VALUES = funcTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(funcTabArr);
    }

    public static FuncTab valueOf(String str) {
        return (FuncTab) Enum.valueOf(FuncTab.class, str);
    }

    public FuncTab(String str, int i) {
    }
}
