package com.ss.android.ugc.aweme.live.model;

import X.C2178921A9f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class AtmosphereShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtmosphereShowType[] $VALUES;
    public static final C2178921A9f Companion;
    public static final AtmosphereShowType Hide;
    public static final AtmosphereShowType Show;
    public final String value;

    public static EnumEntries<AtmosphereShowType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AtmosphereShowType[] values() {
        return (AtmosphereShowType[]) $VALUES.clone();
    }

    static {
        AtmosphereShowType atmosphereShowType = new AtmosphereShowType("Show", 0, "show");
        Show = atmosphereShowType;
        AtmosphereShowType atmosphereShowType2 = new AtmosphereShowType("Hide", 1, "hide");
        Hide = atmosphereShowType2;
        AtmosphereShowType[] atmosphereShowTypeArr = {atmosphereShowType, atmosphereShowType2};
        $VALUES = atmosphereShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atmosphereShowTypeArr);
        Companion = new C2178921A9f();
    }

    public static AtmosphereShowType valueOf(String str) {
        return (AtmosphereShowType) Enum.valueOf(AtmosphereShowType.class, str);
    }

    public AtmosphereShowType(String str, int i, String str2) {
        this.value = str2;
    }
}
