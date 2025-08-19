package com.ss.android.ugc.aweme.live.pullstream;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LivePreviewPrePullStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePreviewPrePullStrategy[] $VALUES;
    public static final LivePreviewPrePullStrategy PREVIEW_COLD_PRE_PULL;
    public static final LivePreviewPrePullStrategy PREVIEW_LIVE_TAB_FIRST_PRE_PULL;
    public final String trigger;

    public static EnumEntries<LivePreviewPrePullStrategy> getEntries() {
        return $ENTRIES;
    }

    public final String getTrigger() {
        return this.trigger;
    }

    public static LivePreviewPrePullStrategy[] values() {
        return (LivePreviewPrePullStrategy[]) $VALUES.clone();
    }

    static {
        LivePreviewPrePullStrategy livePreviewPrePullStrategy = new LivePreviewPrePullStrategy("PREVIEW_COLD_PRE_PULL", 0, "coldboot");
        PREVIEW_COLD_PRE_PULL = livePreviewPrePullStrategy;
        LivePreviewPrePullStrategy livePreviewPrePullStrategy2 = new LivePreviewPrePullStrategy("PREVIEW_LIVE_TAB_FIRST_PRE_PULL", 1, "live_tab_first_pre_pull");
        PREVIEW_LIVE_TAB_FIRST_PRE_PULL = livePreviewPrePullStrategy2;
        LivePreviewPrePullStrategy[] livePreviewPrePullStrategyArr = {livePreviewPrePullStrategy, livePreviewPrePullStrategy2};
        $VALUES = livePreviewPrePullStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePreviewPrePullStrategyArr);
    }

    public static LivePreviewPrePullStrategy valueOf(String str) {
        return (LivePreviewPrePullStrategy) Enum.valueOf(LivePreviewPrePullStrategy.class, str);
    }

    public LivePreviewPrePullStrategy(String str, int i, String str2) {
        this.trigger = str2;
    }
}
