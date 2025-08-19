package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AnchorDescSuffixDisplayStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorDescSuffixDisplayStrategy[] $VALUES;
    public static final AnchorDescSuffixDisplayStrategy SuffixGone;
    public static final AnchorDescSuffixDisplayStrategy SuffixShow;
    public final int value;

    public static EnumEntries<AnchorDescSuffixDisplayStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorDescSuffixDisplayStrategy[] values() {
        return (AnchorDescSuffixDisplayStrategy[]) $VALUES.clone();
    }

    static {
        AnchorDescSuffixDisplayStrategy anchorDescSuffixDisplayStrategy = new AnchorDescSuffixDisplayStrategy("SuffixShow", 0, 0);
        SuffixShow = anchorDescSuffixDisplayStrategy;
        AnchorDescSuffixDisplayStrategy anchorDescSuffixDisplayStrategy2 = new AnchorDescSuffixDisplayStrategy("SuffixGone", 1, 1);
        SuffixGone = anchorDescSuffixDisplayStrategy2;
        AnchorDescSuffixDisplayStrategy[] anchorDescSuffixDisplayStrategyArr = {anchorDescSuffixDisplayStrategy, anchorDescSuffixDisplayStrategy2};
        $VALUES = anchorDescSuffixDisplayStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorDescSuffixDisplayStrategyArr);
    }

    public static AnchorDescSuffixDisplayStrategy valueOf(String str) {
        return (AnchorDescSuffixDisplayStrategy) Enum.valueOf(AnchorDescSuffixDisplayStrategy.class, str);
    }

    public AnchorDescSuffixDisplayStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
