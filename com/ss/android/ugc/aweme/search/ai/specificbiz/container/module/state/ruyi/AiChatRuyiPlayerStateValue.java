package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.ruyi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiChatRuyiPlayerStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatRuyiPlayerStateValue[] $VALUES;
    public static final AiChatRuyiPlayerStateValue IDLE;
    public static final AiChatRuyiPlayerStateValue PLAYING;

    public static EnumEntries<AiChatRuyiPlayerStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatRuyiPlayerStateValue[] values() {
        return (AiChatRuyiPlayerStateValue[]) $VALUES.clone();
    }

    static {
        AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue = new AiChatRuyiPlayerStateValue("IDLE", 0);
        IDLE = aiChatRuyiPlayerStateValue;
        AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue2 = new AiChatRuyiPlayerStateValue("PLAYING", 1);
        PLAYING = aiChatRuyiPlayerStateValue2;
        AiChatRuyiPlayerStateValue[] aiChatRuyiPlayerStateValueArr = {aiChatRuyiPlayerStateValue, aiChatRuyiPlayerStateValue2};
        $VALUES = aiChatRuyiPlayerStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatRuyiPlayerStateValueArr);
    }

    public static AiChatRuyiPlayerStateValue valueOf(String str) {
        return (AiChatRuyiPlayerStateValue) Enum.valueOf(AiChatRuyiPlayerStateValue.class, str);
    }

    public AiChatRuyiPlayerStateValue(String str, int i) {
    }
}
