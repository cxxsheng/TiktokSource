package com.ss.android.ugc.aweme.plugin.xground.player.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LLamaRecordQuality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LLamaRecordQuality[] $VALUES;
    public static final LLamaRecordQuality High;
    public static final LLamaRecordQuality Low;
    public static final LLamaRecordQuality Middle;
    public final int value;

    public static EnumEntries<LLamaRecordQuality> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LLamaRecordQuality[] values() {
        return (LLamaRecordQuality[]) $VALUES.clone();
    }

    static {
        LLamaRecordQuality lLamaRecordQuality = new LLamaRecordQuality("Low", 0, 0);
        Low = lLamaRecordQuality;
        LLamaRecordQuality lLamaRecordQuality2 = new LLamaRecordQuality("Middle", 1, 1);
        Middle = lLamaRecordQuality2;
        LLamaRecordQuality lLamaRecordQuality3 = new LLamaRecordQuality("High", 2, 2);
        High = lLamaRecordQuality3;
        LLamaRecordQuality[] lLamaRecordQualityArr = {lLamaRecordQuality, lLamaRecordQuality2, lLamaRecordQuality3};
        $VALUES = lLamaRecordQualityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lLamaRecordQualityArr);
    }

    public static LLamaRecordQuality valueOf(String str) {
        return (LLamaRecordQuality) Enum.valueOf(LLamaRecordQuality.class, str);
    }

    public LLamaRecordQuality(String str, int i, int i2) {
        this.value = i2;
    }
}
