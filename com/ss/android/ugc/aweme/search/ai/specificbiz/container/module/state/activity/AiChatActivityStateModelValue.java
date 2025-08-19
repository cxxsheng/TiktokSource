package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.activity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiChatActivityStateModelValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatActivityStateModelValue[] $VALUES;
    public static final AiChatActivityStateModelValue PAUSE;
    public static final AiChatActivityStateModelValue RESUME;

    public static EnumEntries<AiChatActivityStateModelValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatActivityStateModelValue[] values() {
        return (AiChatActivityStateModelValue[]) $VALUES.clone();
    }

    static {
        AiChatActivityStateModelValue aiChatActivityStateModelValue = new AiChatActivityStateModelValue("PAUSE", 0);
        PAUSE = aiChatActivityStateModelValue;
        AiChatActivityStateModelValue aiChatActivityStateModelValue2 = new AiChatActivityStateModelValue("RESUME", 1);
        RESUME = aiChatActivityStateModelValue2;
        AiChatActivityStateModelValue[] aiChatActivityStateModelValueArr = {aiChatActivityStateModelValue, aiChatActivityStateModelValue2};
        $VALUES = aiChatActivityStateModelValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatActivityStateModelValueArr);
    }

    public static AiChatActivityStateModelValue valueOf(String str) {
        return (AiChatActivityStateModelValue) Enum.valueOf(AiChatActivityStateModelValue.class, str);
    }

    public AiChatActivityStateModelValue(String str, int i) {
    }
}
