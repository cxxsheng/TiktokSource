package com.ss.android.ugc.aweme.openplatform.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class StageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StageType[] $VALUES;
    public static final StageType Net;
    public static final StageType Normal;
    public static final StageType TOTAL;
    public static final StageType UI;
    public final boolean report = true;

    public static EnumEntries<StageType> getEntries() {
        return $ENTRIES;
    }

    public final boolean getReport() {
        return this.report;
    }

    public static StageType[] values() {
        return (StageType[]) $VALUES.clone();
    }

    static {
        StageType stageType = new StageType("TOTAL", 0);
        TOTAL = stageType;
        StageType stageType2 = new StageType("Net", 1);
        Net = stageType2;
        StageType stageType3 = new StageType("UI", 2);
        UI = stageType3;
        StageType stageType4 = new StageType("Normal", 3);
        Normal = stageType4;
        StageType[] stageTypeArr = {stageType, stageType2, stageType3, stageType4};
        $VALUES = stageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stageTypeArr);
    }

    public static StageType valueOf(String str) {
        return (StageType) Enum.valueOf(StageType.class, str);
    }

    public StageType(String str, int i) {
    }
}
