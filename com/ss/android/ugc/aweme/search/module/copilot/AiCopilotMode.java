package com.ss.android.ugc.aweme.search.module.copilot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiCopilotMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiCopilotMode[] $VALUES;
    public static final AiCopilotMode LOGIC;
    public static final AiCopilotMode VIEW;

    public static EnumEntries<AiCopilotMode> getEntries() {
        return $ENTRIES;
    }

    public static AiCopilotMode[] values() {
        return (AiCopilotMode[]) $VALUES.clone();
    }

    static {
        AiCopilotMode aiCopilotMode = new AiCopilotMode("VIEW", 0);
        VIEW = aiCopilotMode;
        AiCopilotMode aiCopilotMode2 = new AiCopilotMode("LOGIC", 1);
        LOGIC = aiCopilotMode2;
        AiCopilotMode[] aiCopilotModeArr = {aiCopilotMode, aiCopilotMode2};
        $VALUES = aiCopilotModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiCopilotModeArr);
    }

    public static AiCopilotMode valueOf(String str) {
        return (AiCopilotMode) Enum.valueOf(AiCopilotMode.class, str);
    }

    public AiCopilotMode(String str, int i) {
    }
}
