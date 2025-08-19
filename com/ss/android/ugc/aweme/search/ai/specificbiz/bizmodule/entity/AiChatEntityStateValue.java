package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AiChatEntityStateValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiChatEntityStateValue[] $VALUES;
    public static final AiChatEntityStateValue DISMISS;
    public static final AiChatEntityStateValue SHOW;

    public static EnumEntries<AiChatEntityStateValue> getEntries() {
        return $ENTRIES;
    }

    public static AiChatEntityStateValue[] values() {
        return (AiChatEntityStateValue[]) $VALUES.clone();
    }

    static {
        AiChatEntityStateValue aiChatEntityStateValue = new AiChatEntityStateValue("SHOW", 0);
        SHOW = aiChatEntityStateValue;
        AiChatEntityStateValue aiChatEntityStateValue2 = new AiChatEntityStateValue("DISMISS", 1);
        DISMISS = aiChatEntityStateValue2;
        AiChatEntityStateValue[] aiChatEntityStateValueArr = {aiChatEntityStateValue, aiChatEntityStateValue2};
        $VALUES = aiChatEntityStateValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiChatEntityStateValueArr);
    }

    public static AiChatEntityStateValue valueOf(String str) {
        return (AiChatEntityStateValue) Enum.valueOf(AiChatEntityStateValue.class, str);
    }

    public AiChatEntityStateValue(String str, int i) {
    }
}
