package com.ss.android.ugc.aweme.commercialize.pythia;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAdPythiaTimeoutStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdPythiaTimeoutStrategy[] $VALUES;
    public static final FeedAdPythiaTimeoutStrategy CANCEL;
    public static final FeedAdPythiaTimeoutStrategy EXEC;

    public static EnumEntries<FeedAdPythiaTimeoutStrategy> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdPythiaTimeoutStrategy[] values() {
        return (FeedAdPythiaTimeoutStrategy[]) $VALUES.clone();
    }

    static {
        FeedAdPythiaTimeoutStrategy feedAdPythiaTimeoutStrategy = new FeedAdPythiaTimeoutStrategy("CANCEL", 0);
        CANCEL = feedAdPythiaTimeoutStrategy;
        FeedAdPythiaTimeoutStrategy feedAdPythiaTimeoutStrategy2 = new FeedAdPythiaTimeoutStrategy("EXEC", 1);
        EXEC = feedAdPythiaTimeoutStrategy2;
        FeedAdPythiaTimeoutStrategy[] feedAdPythiaTimeoutStrategyArr = {feedAdPythiaTimeoutStrategy, feedAdPythiaTimeoutStrategy2};
        $VALUES = feedAdPythiaTimeoutStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdPythiaTimeoutStrategyArr);
    }

    public static FeedAdPythiaTimeoutStrategy valueOf(String str) {
        return (FeedAdPythiaTimeoutStrategy) Enum.valueOf(FeedAdPythiaTimeoutStrategy.class, str);
    }

    public FeedAdPythiaTimeoutStrategy(String str, int i) {
    }
}
