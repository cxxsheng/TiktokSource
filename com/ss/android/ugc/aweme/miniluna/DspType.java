package com.ss.android.ugc.aweme.miniluna;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DspType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DspType[] $VALUES;
    public static final DspType AWEME_DSP;
    public static final DspType MINI;
    public final String type;

    public static EnumEntries<DspType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DspType[] values() {
        return (DspType[]) $VALUES.clone();
    }

    static {
        DspType dspType = new DspType("MINI", 0, "mini");
        MINI = dspType;
        DspType dspType2 = new DspType("AWEME_DSP", 1, "aweme_dsp");
        AWEME_DSP = dspType2;
        DspType[] dspTypeArr = {dspType, dspType2};
        $VALUES = dspTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dspTypeArr);
    }

    public static DspType valueOf(String str) {
        return (DspType) Enum.valueOf(DspType.class, str);
    }

    public DspType(String str, int i, String str2) {
        this.type = str2;
    }
}
