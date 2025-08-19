package com.ss.android.ugc.aweme.commercialize.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class FeedAdComponentPreloadStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdComponentPreloadStage[] $VALUES;
    public static final FeedAdComponentPreloadStage STAGE_BIND;
    public static final FeedAdComponentPreloadStage STAGE_IDLE;
    public static final FeedAdComponentPreloadStage STAGE_NONE;
    public static final FeedAdComponentPreloadStage STAGE_RENDER_READY;
    public static final FeedAdComponentPreloadStage STAGE_SELECTED;

    public static EnumEntries<FeedAdComponentPreloadStage> getEntries() {
        return $ENTRIES;
    }

    public static FeedAdComponentPreloadStage[] values() {
        return (FeedAdComponentPreloadStage[]) $VALUES.clone();
    }

    static {
        FeedAdComponentPreloadStage feedAdComponentPreloadStage = new FeedAdComponentPreloadStage("STAGE_NONE", 0);
        STAGE_NONE = feedAdComponentPreloadStage;
        FeedAdComponentPreloadStage feedAdComponentPreloadStage2 = new FeedAdComponentPreloadStage("STAGE_BIND", 1);
        STAGE_BIND = feedAdComponentPreloadStage2;
        FeedAdComponentPreloadStage feedAdComponentPreloadStage3 = new FeedAdComponentPreloadStage("STAGE_SELECTED", 2);
        STAGE_SELECTED = feedAdComponentPreloadStage3;
        FeedAdComponentPreloadStage feedAdComponentPreloadStage4 = new FeedAdComponentPreloadStage("STAGE_RENDER_READY", 3);
        STAGE_RENDER_READY = feedAdComponentPreloadStage4;
        FeedAdComponentPreloadStage feedAdComponentPreloadStage5 = new FeedAdComponentPreloadStage("STAGE_IDLE", 4);
        STAGE_IDLE = feedAdComponentPreloadStage5;
        FeedAdComponentPreloadStage[] feedAdComponentPreloadStageArr = {feedAdComponentPreloadStage, feedAdComponentPreloadStage2, feedAdComponentPreloadStage3, feedAdComponentPreloadStage4, feedAdComponentPreloadStage5};
        $VALUES = feedAdComponentPreloadStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdComponentPreloadStageArr);
    }

    public static FeedAdComponentPreloadStage valueOf(String str) {
        return (FeedAdComponentPreloadStage) Enum.valueOf(FeedAdComponentPreloadStage.class, str);
    }

    public FeedAdComponentPreloadStage(String str, int i) {
    }
}
