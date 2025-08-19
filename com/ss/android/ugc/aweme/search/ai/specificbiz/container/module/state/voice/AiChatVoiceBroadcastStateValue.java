package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AiChatVoiceBroadcastStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatVoiceBroadcastStateValue[] $VALUES;
    public static final AiChatVoiceBroadcastStateValue BROADCASTING;
    public static final AiChatVoiceBroadcastStateValue IDLE;

    public static EnumEntries<AiChatVoiceBroadcastStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatVoiceBroadcastStateValue[] values() {
        return (AiChatVoiceBroadcastStateValue[]) $VALUES.clone();
    }

    static {
        AiChatVoiceBroadcastStateValue aiChatVoiceBroadcastStateValue = new AiChatVoiceBroadcastStateValue("IDLE", 0);
        IDLE = aiChatVoiceBroadcastStateValue;
        AiChatVoiceBroadcastStateValue aiChatVoiceBroadcastStateValue2 = new AiChatVoiceBroadcastStateValue("BROADCASTING", 1);
        BROADCASTING = aiChatVoiceBroadcastStateValue2;
        AiChatVoiceBroadcastStateValue[] aiChatVoiceBroadcastStateValueArr = {aiChatVoiceBroadcastStateValue, aiChatVoiceBroadcastStateValue2};
        $VALUES = aiChatVoiceBroadcastStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatVoiceBroadcastStateValueArr);
    }

    public static AiChatVoiceBroadcastStateValue valueOf(String str) {
        return (AiChatVoiceBroadcastStateValue) Enum.valueOf(AiChatVoiceBroadcastStateValue.class, str);
    }

    public AiChatVoiceBroadcastStateValue(String str, int i) {
    }
}
