package com.ss.android.ugc.aweme.search.ai.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AiPerformanceMobTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPerformanceMobTrigger[] $VALUES;
    public static final AiPerformanceMobTrigger Destroy;
    public static final AiPerformanceMobTrigger newChat;
    public static final AiPerformanceMobTrigger onCleared;
    public static final AiPerformanceMobTrigger onStop;
    public static final AiPerformanceMobTrigger switchChat;

    public static EnumEntries<AiPerformanceMobTrigger> getEntries() {
        return $ENTRIES;
    }

    public static AiPerformanceMobTrigger[] values() {
        return (AiPerformanceMobTrigger[]) $VALUES.clone();
    }

    static {
        AiPerformanceMobTrigger aiPerformanceMobTrigger = new AiPerformanceMobTrigger("newChat", 0);
        newChat = aiPerformanceMobTrigger;
        AiPerformanceMobTrigger aiPerformanceMobTrigger2 = new AiPerformanceMobTrigger("Destroy", 1);
        Destroy = aiPerformanceMobTrigger2;
        AiPerformanceMobTrigger aiPerformanceMobTrigger3 = new AiPerformanceMobTrigger("onCleared", 2);
        onCleared = aiPerformanceMobTrigger3;
        AiPerformanceMobTrigger aiPerformanceMobTrigger4 = new AiPerformanceMobTrigger("onStop", 3);
        onStop = aiPerformanceMobTrigger4;
        AiPerformanceMobTrigger aiPerformanceMobTrigger5 = new AiPerformanceMobTrigger("switchChat", 4);
        switchChat = aiPerformanceMobTrigger5;
        AiPerformanceMobTrigger[] aiPerformanceMobTriggerArr = {aiPerformanceMobTrigger, aiPerformanceMobTrigger2, aiPerformanceMobTrigger3, aiPerformanceMobTrigger4, aiPerformanceMobTrigger5};
        $VALUES = aiPerformanceMobTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPerformanceMobTriggerArr);
    }

    public static AiPerformanceMobTrigger valueOf(String str) {
        return (AiPerformanceMobTrigger) Enum.valueOf(AiPerformanceMobTrigger.class, str);
    }

    public AiPerformanceMobTrigger(String str, int i) {
    }
}
