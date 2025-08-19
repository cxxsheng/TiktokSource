package com.ss.android.ugc.aweme.ad.insertionad.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardState[] $VALUES;
    public static final CardState CARD_DELAY;
    public static final CardState CARD_FAIL;
    public static final CardState CARD_READY;
    public static final CardState CARD_START;
    public static final CardState CARD_SUCCESS;
    public static final CardState IDLE;

    public static EnumEntries<CardState> getEntries() {
        return $ENTRIES;
    }

    public static CardState[] values() {
        return (CardState[]) $VALUES.clone();
    }

    static {
        CardState cardState = new CardState("IDLE", 0);
        IDLE = cardState;
        CardState cardState2 = new CardState("CARD_START", 1);
        CARD_START = cardState2;
        CardState cardState3 = new CardState("CARD_SUCCESS", 2);
        CARD_SUCCESS = cardState3;
        CardState cardState4 = new CardState("CARD_FAIL", 3);
        CARD_FAIL = cardState4;
        CardState cardState5 = new CardState("CARD_DELAY", 4);
        CARD_DELAY = cardState5;
        CardState cardState6 = new CardState("CARD_READY", 5);
        CARD_READY = cardState6;
        CardState[] cardStateArr = {cardState, cardState2, cardState3, cardState4, cardState5, cardState6};
        $VALUES = cardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardStateArr);
    }

    public static CardState valueOf(String str) {
        return (CardState) Enum.valueOf(CardState.class, str);
    }

    public CardState(String str, int i) {
    }
}
