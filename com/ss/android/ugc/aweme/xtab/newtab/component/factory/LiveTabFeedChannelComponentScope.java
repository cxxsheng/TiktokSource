package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LiveTabFeedChannelComponentScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveTabFeedChannelComponentScope[] $VALUES;
    public static final LiveTabFeedChannelComponentScope DEFAULT;

    public static EnumEntries<LiveTabFeedChannelComponentScope> getEntries() {
        return $ENTRIES;
    }

    public static LiveTabFeedChannelComponentScope[] values() {
        return (LiveTabFeedChannelComponentScope[]) $VALUES.clone();
    }

    static {
        LiveTabFeedChannelComponentScope liveTabFeedChannelComponentScope = new LiveTabFeedChannelComponentScope();
        DEFAULT = liveTabFeedChannelComponentScope;
        LiveTabFeedChannelComponentScope[] liveTabFeedChannelComponentScopeArr = {liveTabFeedChannelComponentScope};
        $VALUES = liveTabFeedChannelComponentScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTabFeedChannelComponentScopeArr);
    }

    public static LiveTabFeedChannelComponentScope valueOf(String str) {
        return (LiveTabFeedChannelComponentScope) Enum.valueOf(LiveTabFeedChannelComponentScope.class, str);
    }
}
