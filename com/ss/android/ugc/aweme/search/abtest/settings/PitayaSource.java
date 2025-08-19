package com.ss.android.ugc.aweme.search.abtest.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PitayaSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PitayaSource[] $VALUES;
    public static final PitayaSource BOTH;
    public static final PitayaSource NATIVE;
    public static final PitayaSource NONE;
    public static final PitayaSource SCHEMA;

    public static EnumEntries<PitayaSource> getEntries() {
        return $ENTRIES;
    }

    public static PitayaSource[] values() {
        return (PitayaSource[]) $VALUES.clone();
    }

    static {
        PitayaSource pitayaSource = new PitayaSource("NONE", 0);
        NONE = pitayaSource;
        PitayaSource pitayaSource2 = new PitayaSource("NATIVE", 1);
        NATIVE = pitayaSource2;
        PitayaSource pitayaSource3 = new PitayaSource("SCHEMA", 2);
        SCHEMA = pitayaSource3;
        PitayaSource pitayaSource4 = new PitayaSource("BOTH", 3);
        BOTH = pitayaSource4;
        PitayaSource[] pitayaSourceArr = {pitayaSource, pitayaSource2, pitayaSource3, pitayaSource4};
        $VALUES = pitayaSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pitayaSourceArr);
    }

    public static PitayaSource valueOf(String str) {
        return (PitayaSource) Enum.valueOf(PitayaSource.class, str);
    }

    public PitayaSource(String str, int i) {
    }
}
