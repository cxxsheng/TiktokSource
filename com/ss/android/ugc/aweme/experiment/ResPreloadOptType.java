package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ResPreloadOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResPreloadOptType[] $VALUES;
    public static final ResPreloadOptType EnableMainNita;
    public static final ResPreloadOptType EnableMainOnly;
    public static final ResPreloadOptType Font;
    public final int value;

    public static EnumEntries<ResPreloadOptType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ResPreloadOptType[] values() {
        return (ResPreloadOptType[]) $VALUES.clone();
    }

    static {
        ResPreloadOptType resPreloadOptType = new ResPreloadOptType("EnableMainOnly", 0, 1);
        EnableMainOnly = resPreloadOptType;
        ResPreloadOptType resPreloadOptType2 = new ResPreloadOptType("EnableMainNita", 1, 2);
        EnableMainNita = resPreloadOptType2;
        ResPreloadOptType resPreloadOptType3 = new ResPreloadOptType("Font", 2, 4);
        Font = resPreloadOptType3;
        ResPreloadOptType[] resPreloadOptTypeArr = {resPreloadOptType, resPreloadOptType2, resPreloadOptType3};
        $VALUES = resPreloadOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resPreloadOptTypeArr);
    }

    public static ResPreloadOptType valueOf(String str) {
        return (ResPreloadOptType) Enum.valueOf(ResPreloadOptType.class, str);
    }

    public ResPreloadOptType(String str, int i, int i2) {
        this.value = i2;
    }
}
