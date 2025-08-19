package com.bytedance.locallife.aweme.groupon.bizmodule.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedRenderTriggerReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedRenderTriggerReason[] $VALUES;
    public static final FeedRenderTriggerReason GROUPON_RESUME;
    public static final FeedRenderTriggerReason HALFPAGE_RENDER_FINISH;
    public static final FeedRenderTriggerReason TIMEOUT;
    public final String desc;

    public static EnumEntries<FeedRenderTriggerReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static FeedRenderTriggerReason[] values() {
        return (FeedRenderTriggerReason[]) $VALUES.clone();
    }

    static {
        FeedRenderTriggerReason feedRenderTriggerReason = new FeedRenderTriggerReason("GROUPON_RESUME", 0, "回到团购");
        GROUPON_RESUME = feedRenderTriggerReason;
        FeedRenderTriggerReason feedRenderTriggerReason2 = new FeedRenderTriggerReason("TIMEOUT", 1, "超时");
        TIMEOUT = feedRenderTriggerReason2;
        FeedRenderTriggerReason feedRenderTriggerReason3 = new FeedRenderTriggerReason("HALFPAGE_RENDER_FINISH", 2, "半层页面渲染完成");
        HALFPAGE_RENDER_FINISH = feedRenderTriggerReason3;
        FeedRenderTriggerReason[] feedRenderTriggerReasonArr = {feedRenderTriggerReason, feedRenderTriggerReason2, feedRenderTriggerReason3};
        $VALUES = feedRenderTriggerReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedRenderTriggerReasonArr);
    }

    public static FeedRenderTriggerReason valueOf(String str) {
        return (FeedRenderTriggerReason) Enum.valueOf(FeedRenderTriggerReason.class, str);
    }

    public FeedRenderTriggerReason(String str, int i, String str2) {
        this.desc = str2;
    }
}
