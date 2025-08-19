package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class AiChatShareStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatShareStateValue[] $VALUES;
    public static final AiChatShareStateValue NORMAL;
    public static final AiChatShareStateValue SELECTED;

    public static EnumEntries<AiChatShareStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatShareStateValue[] values() {
        return (AiChatShareStateValue[]) $VALUES.clone();
    }

    static {
        AiChatShareStateValue aiChatShareStateValue = new AiChatShareStateValue("NORMAL", 0);
        NORMAL = aiChatShareStateValue;
        AiChatShareStateValue aiChatShareStateValue2 = new AiChatShareStateValue("SELECTED", 1);
        SELECTED = aiChatShareStateValue2;
        AiChatShareStateValue[] aiChatShareStateValueArr = {aiChatShareStateValue, aiChatShareStateValue2};
        $VALUES = aiChatShareStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatShareStateValueArr);
    }

    public static AiChatShareStateValue valueOf(String str) {
        return (AiChatShareStateValue) Enum.valueOf(AiChatShareStateValue.class, str);
    }

    public AiChatShareStateValue(String str, int i) {
    }
}
