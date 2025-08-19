package com.ss.android.ugc.aweme.player.sdk.smart;

import X.C774470UJm;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PerfLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PerfLevel[] $VALUES;
    public static final C774470UJm Companion;
    public static final PerfLevel INSTANT;
    public static final PerfLevel RECENT;
    public static final PerfLevel STABLE;
    public final int level;

    public static EnumEntries<PerfLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static PerfLevel[] values() {
        return (PerfLevel[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UJm] */
    static {
        PerfLevel perfLevel = new PerfLevel("INSTANT", 0, 0);
        INSTANT = perfLevel;
        PerfLevel perfLevel2 = new PerfLevel("RECENT", 1, 1);
        RECENT = perfLevel2;
        PerfLevel perfLevel3 = new PerfLevel("STABLE", 2, 2);
        STABLE = perfLevel3;
        PerfLevel[] perfLevelArr = {perfLevel, perfLevel2, perfLevel3};
        $VALUES = perfLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(perfLevelArr);
        Companion = new Object() { // from class: X.0UJm
        };
    }

    public static PerfLevel valueOf(String str) {
        return (PerfLevel) Enum.valueOf(PerfLevel.class, str);
    }

    public PerfLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
