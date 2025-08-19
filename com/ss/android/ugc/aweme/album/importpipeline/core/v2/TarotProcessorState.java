package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class TarotProcessorState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TarotProcessorState[] $VALUES;
    public static final TarotProcessorState ASYNC_PROCESSING;
    public static final TarotProcessorState FINISH;
    public static final TarotProcessorState PROCESSING;

    public static EnumEntries<TarotProcessorState> getEntries() {
        return $ENTRIES;
    }

    public static TarotProcessorState[] values() {
        return (TarotProcessorState[]) $VALUES.clone();
    }

    static {
        TarotProcessorState tarotProcessorState = new TarotProcessorState("PROCESSING", 0);
        PROCESSING = tarotProcessorState;
        TarotProcessorState tarotProcessorState2 = new TarotProcessorState("ASYNC_PROCESSING", 1);
        ASYNC_PROCESSING = tarotProcessorState2;
        TarotProcessorState tarotProcessorState3 = new TarotProcessorState("FINISH", 2);
        FINISH = tarotProcessorState3;
        TarotProcessorState[] tarotProcessorStateArr = {tarotProcessorState, tarotProcessorState2, tarotProcessorState3};
        $VALUES = tarotProcessorStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tarotProcessorStateArr);
    }

    public static TarotProcessorState valueOf(String str) {
        return (TarotProcessorState) Enum.valueOf(TarotProcessorState.class, str);
    }

    public TarotProcessorState(String str, int i) {
    }
}
