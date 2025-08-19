package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class SlotsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlotsType[] $VALUES;
    public static final SlotsType MUSIC;
    public static final SlotsType ORIGINAL;

    public static EnumEntries<SlotsType> getEntries() {
        return $ENTRIES;
    }

    public static SlotsType[] values() {
        return (SlotsType[]) $VALUES.clone();
    }

    static {
        SlotsType slotsType = new SlotsType("ORIGINAL", 0);
        ORIGINAL = slotsType;
        SlotsType slotsType2 = new SlotsType("MUSIC", 1);
        MUSIC = slotsType2;
        SlotsType[] slotsTypeArr = {slotsType, slotsType2};
        $VALUES = slotsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slotsTypeArr);
    }

    public static SlotsType valueOf(String str) {
        return (SlotsType) Enum.valueOf(SlotsType.class, str);
    }

    public SlotsType(String str, int i) {
    }
}
