package com.ss.android.ugc.aweme.feed.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class HunterLogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HunterLogType[] $VALUES;
    public static final HunterLogType DATA;
    public static final HunterLogType LOGIC;
    public static final HunterLogType UI;
    public final String type;

    public static EnumEntries<HunterLogType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static HunterLogType[] values() {
        return (HunterLogType[]) $VALUES.clone();
    }

    static {
        HunterLogType hunterLogType = new HunterLogType("DATA", 0, "data");
        DATA = hunterLogType;
        HunterLogType hunterLogType2 = new HunterLogType("UI", 1, "ui");
        UI = hunterLogType2;
        HunterLogType hunterLogType3 = new HunterLogType("LOGIC", 2, "logic");
        LOGIC = hunterLogType3;
        HunterLogType[] hunterLogTypeArr = {hunterLogType, hunterLogType2, hunterLogType3};
        $VALUES = hunterLogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hunterLogTypeArr);
    }

    public static HunterLogType valueOf(String str) {
        return (HunterLogType) Enum.valueOf(HunterLogType.class, str);
    }

    public HunterLogType(String str, int i, String str2) {
        this.type = str2;
    }
}
