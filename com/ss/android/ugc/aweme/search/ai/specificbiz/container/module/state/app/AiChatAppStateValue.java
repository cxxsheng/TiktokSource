package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.app;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AiChatAppStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatAppStateValue[] $VALUES;
    public static final AiChatAppStateValue BACKGROUND;
    public static final AiChatAppStateValue FOREGROUND;

    public static EnumEntries<AiChatAppStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatAppStateValue[] values() {
        return (AiChatAppStateValue[]) $VALUES.clone();
    }

    static {
        AiChatAppStateValue aiChatAppStateValue = new AiChatAppStateValue("FOREGROUND", 0);
        FOREGROUND = aiChatAppStateValue;
        AiChatAppStateValue aiChatAppStateValue2 = new AiChatAppStateValue("BACKGROUND", 1);
        BACKGROUND = aiChatAppStateValue2;
        AiChatAppStateValue[] aiChatAppStateValueArr = {aiChatAppStateValue, aiChatAppStateValue2};
        $VALUES = aiChatAppStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatAppStateValueArr);
    }

    public static AiChatAppStateValue valueOf(String str) {
        return (AiChatAppStateValue) Enum.valueOf(AiChatAppStateValue.class, str);
    }

    public AiChatAppStateValue(String str, int i) {
    }
}
