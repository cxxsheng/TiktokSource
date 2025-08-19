package com.ss.android.ugc.aweme.teen.base.ui.seekbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class SeekBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeekBarType[] $VALUES;
    public static final SeekBarType ALBUM;
    public static final SeekBarType DETAIL;
    public static final SeekBarType FEED;
    public static final SeekBarType UN_KNOW;

    public static EnumEntries<SeekBarType> getEntries() {
        return $ENTRIES;
    }

    public static SeekBarType[] values() {
        return (SeekBarType[]) $VALUES.clone();
    }

    static {
        SeekBarType seekBarType = new SeekBarType("FEED", 0);
        FEED = seekBarType;
        SeekBarType seekBarType2 = new SeekBarType("ALBUM", 1);
        ALBUM = seekBarType2;
        SeekBarType seekBarType3 = new SeekBarType("DETAIL", 2);
        DETAIL = seekBarType3;
        SeekBarType seekBarType4 = new SeekBarType("UN_KNOW", 3);
        UN_KNOW = seekBarType4;
        SeekBarType[] seekBarTypeArr = {seekBarType, seekBarType2, seekBarType3, seekBarType4};
        $VALUES = seekBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seekBarTypeArr);
    }

    public static SeekBarType valueOf(String str) {
        return (SeekBarType) Enum.valueOf(SeekBarType.class, str);
    }

    public SeekBarType(String str, int i) {
    }
}
