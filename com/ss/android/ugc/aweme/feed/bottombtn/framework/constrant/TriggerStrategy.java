package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TriggerStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerStrategy[] $VALUES;
    public static final TriggerStrategy COLLECT;
    public static final TriggerStrategy COMMENT;
    public static final TriggerStrategy DIGG;
    public static final TriggerStrategy DIRECT_SHOW;
    public static final TriggerStrategy FOLLOW;
    public static final TriggerStrategy PLAY_PROGRESS;
    public static final TriggerStrategy SHARE;
    public static final TriggerStrategy STAY_TIME;
    public static final TriggerStrategy VIDEO_PLAY_COMPLETED;
    public final int value;

    public static EnumEntries<TriggerStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TriggerStrategy[] values() {
        return (TriggerStrategy[]) $VALUES.clone();
    }

    static {
        TriggerStrategy triggerStrategy = new TriggerStrategy("DIRECT_SHOW", 0, 0);
        DIRECT_SHOW = triggerStrategy;
        TriggerStrategy triggerStrategy2 = new TriggerStrategy("COLLECT", 1, 1);
        COLLECT = triggerStrategy2;
        TriggerStrategy triggerStrategy3 = new TriggerStrategy("DIGG", 2, 2);
        DIGG = triggerStrategy3;
        TriggerStrategy triggerStrategy4 = new TriggerStrategy("PLAY_PROGRESS", 3, 3);
        PLAY_PROGRESS = triggerStrategy4;
        TriggerStrategy triggerStrategy5 = new TriggerStrategy("COMMENT", 4, 4);
        COMMENT = triggerStrategy5;
        TriggerStrategy triggerStrategy6 = new TriggerStrategy("SHARE", 5, 5);
        SHARE = triggerStrategy6;
        TriggerStrategy triggerStrategy7 = new TriggerStrategy("FOLLOW", 6, 6);
        FOLLOW = triggerStrategy7;
        TriggerStrategy triggerStrategy8 = new TriggerStrategy("STAY_TIME", 7, 7);
        STAY_TIME = triggerStrategy8;
        TriggerStrategy triggerStrategy9 = new TriggerStrategy("VIDEO_PLAY_COMPLETED", 8, 10000);
        VIDEO_PLAY_COMPLETED = triggerStrategy9;
        TriggerStrategy[] triggerStrategyArr = {triggerStrategy, triggerStrategy2, triggerStrategy3, triggerStrategy4, triggerStrategy5, triggerStrategy6, triggerStrategy7, triggerStrategy8, triggerStrategy9};
        $VALUES = triggerStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerStrategyArr);
    }

    public static TriggerStrategy valueOf(String str) {
        return (TriggerStrategy) Enum.valueOf(TriggerStrategy.class, str);
    }

    public TriggerStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
