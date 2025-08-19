package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiChatPlayerStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatPlayerStateValue[] $VALUES;
    public static final AiChatPlayerStateValue IDLE;
    public static final AiChatPlayerStateValue PLAYING;

    public static EnumEntries<AiChatPlayerStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatPlayerStateValue[] values() {
        return (AiChatPlayerStateValue[]) $VALUES.clone();
    }

    static {
        AiChatPlayerStateValue aiChatPlayerStateValue = new AiChatPlayerStateValue("IDLE", 0);
        IDLE = aiChatPlayerStateValue;
        AiChatPlayerStateValue aiChatPlayerStateValue2 = new AiChatPlayerStateValue("PLAYING", 1);
        PLAYING = aiChatPlayerStateValue2;
        AiChatPlayerStateValue[] aiChatPlayerStateValueArr = {aiChatPlayerStateValue, aiChatPlayerStateValue2};
        $VALUES = aiChatPlayerStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatPlayerStateValueArr);
    }

    public static AiChatPlayerStateValue valueOf(String str) {
        return (AiChatPlayerStateValue) Enum.valueOf(AiChatPlayerStateValue.class, str);
    }

    public AiChatPlayerStateValue(String str, int i) {
    }
}
