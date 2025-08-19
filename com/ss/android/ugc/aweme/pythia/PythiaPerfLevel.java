package com.ss.android.ugc.aweme.pythia;

import X.C1017460cTV;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class PythiaPerfLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PythiaPerfLevel[] $VALUES;
    public static final C1017460cTV Companion;
    public static final PythiaPerfLevel INSTANT;
    public static final PythiaPerfLevel RECENT;
    public static final PythiaPerfLevel STABLE;
    public final int level;

    public static EnumEntries<PythiaPerfLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static PythiaPerfLevel[] values() {
        return (PythiaPerfLevel[]) $VALUES.clone();
    }

    static {
        PythiaPerfLevel pythiaPerfLevel = new PythiaPerfLevel("INSTANT", 0, 0);
        INSTANT = pythiaPerfLevel;
        PythiaPerfLevel pythiaPerfLevel2 = new PythiaPerfLevel("RECENT", 1, 1);
        RECENT = pythiaPerfLevel2;
        PythiaPerfLevel pythiaPerfLevel3 = new PythiaPerfLevel("STABLE", 2, 2);
        STABLE = pythiaPerfLevel3;
        PythiaPerfLevel[] pythiaPerfLevelArr = {pythiaPerfLevel, pythiaPerfLevel2, pythiaPerfLevel3};
        $VALUES = pythiaPerfLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pythiaPerfLevelArr);
        Companion = new C1017460cTV();
    }

    public static PythiaPerfLevel valueOf(String str) {
        return (PythiaPerfLevel) Enum.valueOf(PythiaPerfLevel.class, str);
    }

    public PythiaPerfLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
