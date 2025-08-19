package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiMediaContextStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiMediaContextStateValue[] $VALUES;
    public static final AiMediaContextStateValue PAUSE;
    public static final AiMediaContextStateValue RESUME;

    public static EnumEntries<AiMediaContextStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiMediaContextStateValue[] values() {
        return (AiMediaContextStateValue[]) $VALUES.clone();
    }

    static {
        AiMediaContextStateValue aiMediaContextStateValue = new AiMediaContextStateValue("PAUSE", 0);
        PAUSE = aiMediaContextStateValue;
        AiMediaContextStateValue aiMediaContextStateValue2 = new AiMediaContextStateValue("RESUME", 1);
        RESUME = aiMediaContextStateValue2;
        AiMediaContextStateValue[] aiMediaContextStateValueArr = {aiMediaContextStateValue, aiMediaContextStateValue2};
        $VALUES = aiMediaContextStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiMediaContextStateValueArr);
    }

    public static AiMediaContextStateValue valueOf(String str) {
        return (AiMediaContextStateValue) Enum.valueOf(AiMediaContextStateValue.class, str);
    }

    public AiMediaContextStateValue(String str, int i) {
    }
}
