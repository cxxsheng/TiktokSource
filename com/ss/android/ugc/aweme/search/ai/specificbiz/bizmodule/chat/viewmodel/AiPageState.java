package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPageState[] $VALUES;
    public static final AiPageState CHAT;

    public static EnumEntries<AiPageState> getEntries() {
        return $ENTRIES;
    }

    public static AiPageState[] values() {
        return (AiPageState[]) $VALUES.clone();
    }

    static {
        AiPageState aiPageState = new AiPageState();
        CHAT = aiPageState;
        AiPageState[] aiPageStateArr = {aiPageState};
        $VALUES = aiPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPageStateArr);
    }

    public static AiPageState valueOf(String str) {
        return (AiPageState) Enum.valueOf(AiPageState.class, str);
    }
}
