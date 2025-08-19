package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiPageStateV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPageStateV2[] $VALUES;
    public static final AiPageStateV2 CONVERSATION;
    public static final AiPageStateV2 WELCOME;

    public static EnumEntries<AiPageStateV2> getEntries() {
        return $ENTRIES;
    }

    public static AiPageStateV2[] values() {
        return (AiPageStateV2[]) $VALUES.clone();
    }

    static {
        AiPageStateV2 aiPageStateV2 = new AiPageStateV2("WELCOME", 0);
        WELCOME = aiPageStateV2;
        AiPageStateV2 aiPageStateV22 = new AiPageStateV2("CONVERSATION", 1);
        CONVERSATION = aiPageStateV22;
        AiPageStateV2[] aiPageStateV2Arr = {aiPageStateV2, aiPageStateV22};
        $VALUES = aiPageStateV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPageStateV2Arr);
    }

    public static AiPageStateV2 valueOf(String str) {
        return (AiPageStateV2) Enum.valueOf(AiPageStateV2.class, str);
    }

    public AiPageStateV2(String str, int i) {
    }
}
