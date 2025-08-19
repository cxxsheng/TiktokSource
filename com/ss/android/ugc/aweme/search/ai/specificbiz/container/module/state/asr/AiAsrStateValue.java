package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiAsrStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiAsrStateValue[] $VALUES;
    public static final AiAsrStateValue IDLE;
    public static final AiAsrStateValue RECORDING;

    public static EnumEntries<AiAsrStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiAsrStateValue[] values() {
        return (AiAsrStateValue[]) $VALUES.clone();
    }

    static {
        AiAsrStateValue aiAsrStateValue = new AiAsrStateValue("IDLE", 0);
        IDLE = aiAsrStateValue;
        AiAsrStateValue aiAsrStateValue2 = new AiAsrStateValue("RECORDING", 1);
        RECORDING = aiAsrStateValue2;
        AiAsrStateValue[] aiAsrStateValueArr = {aiAsrStateValue, aiAsrStateValue2};
        $VALUES = aiAsrStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiAsrStateValueArr);
    }

    public static AiAsrStateValue valueOf(String str) {
        return (AiAsrStateValue) Enum.valueOf(AiAsrStateValue.class, str);
    }

    public AiAsrStateValue(String str, int i) {
    }
}
