package com.bytedance.locallife.aweme.groupon.guesslike.contain.play;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class CardPlayStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardPlayStrategy[] $VALUES;
    public static final CardPlayStrategy ALL;
    public static final CardPlayStrategy NONE;
    public static final CardPlayStrategy ONLY_LIVE;
    public static final CardPlayStrategy ONLY_VIDEO;

    public static EnumEntries<CardPlayStrategy> getEntries() {
        return $ENTRIES;
    }

    public static CardPlayStrategy[] values() {
        return (CardPlayStrategy[]) $VALUES.clone();
    }

    static {
        CardPlayStrategy cardPlayStrategy = new CardPlayStrategy("ALL", 0);
        ALL = cardPlayStrategy;
        CardPlayStrategy cardPlayStrategy2 = new CardPlayStrategy("ONLY_VIDEO", 1);
        ONLY_VIDEO = cardPlayStrategy2;
        CardPlayStrategy cardPlayStrategy3 = new CardPlayStrategy("ONLY_LIVE", 2);
        ONLY_LIVE = cardPlayStrategy3;
        CardPlayStrategy cardPlayStrategy4 = new CardPlayStrategy("NONE", 3);
        NONE = cardPlayStrategy4;
        CardPlayStrategy[] cardPlayStrategyArr = {cardPlayStrategy, cardPlayStrategy2, cardPlayStrategy3, cardPlayStrategy4};
        $VALUES = cardPlayStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardPlayStrategyArr);
    }

    public static CardPlayStrategy valueOf(String str) {
        return (CardPlayStrategy) Enum.valueOf(CardPlayStrategy.class, str);
    }

    public CardPlayStrategy(String str, int i) {
    }
}
