package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NLETimeEffectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NLETimeEffectType[] $VALUES;
    public static final NLETimeEffectType NORMAL;
    public static final NLETimeEffectType REPEAT;
    public static final NLETimeEffectType REWIND;
    public static final NLETimeEffectType SLOW;
    public final long type;

    public static EnumEntries<NLETimeEffectType> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static NLETimeEffectType[] values() {
        return (NLETimeEffectType[]) $VALUES.clone();
    }

    static {
        NLETimeEffectType nLETimeEffectType = new NLETimeEffectType("NORMAL", 0, 0L);
        NORMAL = nLETimeEffectType;
        NLETimeEffectType nLETimeEffectType2 = new NLETimeEffectType("REWIND", 1, 1L);
        REWIND = nLETimeEffectType2;
        NLETimeEffectType nLETimeEffectType3 = new NLETimeEffectType("REPEAT", 2, 2L);
        REPEAT = nLETimeEffectType3;
        NLETimeEffectType nLETimeEffectType4 = new NLETimeEffectType("SLOW", 3, 3L);
        SLOW = nLETimeEffectType4;
        NLETimeEffectType[] nLETimeEffectTypeArr = {nLETimeEffectType, nLETimeEffectType2, nLETimeEffectType3, nLETimeEffectType4};
        $VALUES = nLETimeEffectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nLETimeEffectTypeArr);
    }

    public static NLETimeEffectType valueOf(String str) {
        return (NLETimeEffectType) Enum.valueOf(NLETimeEffectType.class, str);
    }

    public NLETimeEffectType(String str, int i, long j) {
        this.type = j;
    }
}
