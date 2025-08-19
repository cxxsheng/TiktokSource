package com.ss.android.ugc.aweme.minilunaplayer.views.seek;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeekBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeekBarType[] $VALUES;
    public static final SeekBarType DO_NOT_SHOW_CHORUS;
    public static final SeekBarType SHOW_CHORUS_END_POINT;
    public static final SeekBarType SHOW_CHORUS_LINE;
    public static final SeekBarType SHOW_CHORUS_START_AND_END_POINT;
    public static final SeekBarType SHOW_CHORUS_START_POINT;

    public static EnumEntries<SeekBarType> getEntries() {
        return $ENTRIES;
    }

    public static SeekBarType[] values() {
        return (SeekBarType[]) $VALUES.clone();
    }

    static {
        SeekBarType seekBarType = new SeekBarType("SHOW_CHORUS_START_POINT", 0);
        SHOW_CHORUS_START_POINT = seekBarType;
        SeekBarType seekBarType2 = new SeekBarType("SHOW_CHORUS_END_POINT", 1);
        SHOW_CHORUS_END_POINT = seekBarType2;
        SeekBarType seekBarType3 = new SeekBarType("SHOW_CHORUS_START_AND_END_POINT", 2);
        SHOW_CHORUS_START_AND_END_POINT = seekBarType3;
        SeekBarType seekBarType4 = new SeekBarType("SHOW_CHORUS_LINE", 3);
        SHOW_CHORUS_LINE = seekBarType4;
        SeekBarType seekBarType5 = new SeekBarType("DO_NOT_SHOW_CHORUS", 4);
        DO_NOT_SHOW_CHORUS = seekBarType5;
        SeekBarType[] seekBarTypeArr = {seekBarType, seekBarType2, seekBarType3, seekBarType4, seekBarType5};
        $VALUES = seekBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seekBarTypeArr);
    }

    public static SeekBarType valueOf(String str) {
        return (SeekBarType) Enum.valueOf(SeekBarType.class, str);
    }

    public SeekBarType(String str, int i) {
    }
}
