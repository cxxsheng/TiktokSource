package com.ss.android.ugc.aweme.dsp.guider;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DspTutorialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DspTutorialType[] $VALUES;
    public static final DspTutorialType AUTHORIZE_POPUP;
    public static final DspTutorialType BACKWARD;
    public static final DspTutorialType COLLECT_SONG;
    public static final DspTutorialType LUNA;
    public static final DspTutorialType OPEN_AND_TO_MY_MUSIC;
    public static final DspTutorialType SHIFT;
    public static final DspTutorialType SLIDE_TO_MY_COLLECTION;
    public static final DspTutorialType TO_MY_MUSIC;

    public static EnumEntries<DspTutorialType> getEntries() {
        return $ENTRIES;
    }

    public static DspTutorialType[] values() {
        return (DspTutorialType[]) $VALUES.clone();
    }

    static {
        DspTutorialType dspTutorialType = new DspTutorialType("BACKWARD", 0);
        BACKWARD = dspTutorialType;
        DspTutorialType dspTutorialType2 = new DspTutorialType("COLLECT_SONG", 1);
        COLLECT_SONG = dspTutorialType2;
        DspTutorialType dspTutorialType3 = new DspTutorialType("SLIDE_TO_MY_COLLECTION", 2);
        SLIDE_TO_MY_COLLECTION = dspTutorialType3;
        DspTutorialType dspTutorialType4 = new DspTutorialType("SHIFT", 3);
        SHIFT = dspTutorialType4;
        DspTutorialType dspTutorialType5 = new DspTutorialType("AUTHORIZE_POPUP", 4);
        AUTHORIZE_POPUP = dspTutorialType5;
        DspTutorialType dspTutorialType6 = new DspTutorialType("TO_MY_MUSIC", 5);
        TO_MY_MUSIC = dspTutorialType6;
        DspTutorialType dspTutorialType7 = new DspTutorialType("OPEN_AND_TO_MY_MUSIC", 6);
        OPEN_AND_TO_MY_MUSIC = dspTutorialType7;
        DspTutorialType dspTutorialType8 = new DspTutorialType("LUNA", 7);
        LUNA = dspTutorialType8;
        DspTutorialType[] dspTutorialTypeArr = {dspTutorialType, dspTutorialType2, dspTutorialType3, dspTutorialType4, dspTutorialType5, dspTutorialType6, dspTutorialType7, dspTutorialType8};
        $VALUES = dspTutorialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dspTutorialTypeArr);
    }

    public static DspTutorialType valueOf(String str) {
        return (DspTutorialType) Enum.valueOf(DspTutorialType.class, str);
    }

    public DspTutorialType(String str, int i) {
    }
}
