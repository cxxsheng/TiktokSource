package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiStreamTypingStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiStreamTypingStateValue[] $VALUES;
    public static final AiStreamTypingStateValue PAUSE;
    public static final AiStreamTypingStateValue RESUME;

    public static EnumEntries<AiStreamTypingStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiStreamTypingStateValue[] values() {
        return (AiStreamTypingStateValue[]) $VALUES.clone();
    }

    static {
        AiStreamTypingStateValue aiStreamTypingStateValue = new AiStreamTypingStateValue("PAUSE", 0);
        PAUSE = aiStreamTypingStateValue;
        AiStreamTypingStateValue aiStreamTypingStateValue2 = new AiStreamTypingStateValue("RESUME", 1);
        RESUME = aiStreamTypingStateValue2;
        AiStreamTypingStateValue[] aiStreamTypingStateValueArr = {aiStreamTypingStateValue, aiStreamTypingStateValue2};
        $VALUES = aiStreamTypingStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiStreamTypingStateValueArr);
    }

    public static AiStreamTypingStateValue valueOf(String str) {
        return (AiStreamTypingStateValue) Enum.valueOf(AiStreamTypingStateValue.class, str);
    }

    public AiStreamTypingStateValue(String str, int i) {
    }
}
