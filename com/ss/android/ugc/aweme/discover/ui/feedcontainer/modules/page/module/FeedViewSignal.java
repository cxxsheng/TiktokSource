package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class FeedViewSignal {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedViewSignal[] $VALUES;
    public static final FeedViewSignal BEFORE_REFRESH_DATA;
    public static final FeedViewSignal ON_FORECAST_REFRESH_VIEW_DRAW_END;
    public static final FeedViewSignal ON_HANDLE_REFRESH_SUCCESS;
    public static final FeedViewSignal ON_LOAD_MORE_DATA_END;
    public static final FeedViewSignal ON_PATCH_REFRESH_VIEW_DRAW_END;
    public static final FeedViewSignal ON_REFRESH_VIEW_DRAW_END;
    public Object what;

    public static EnumEntries<FeedViewSignal> getEntries() {
        return $ENTRIES;
    }

    public final Object getWhat() {
        return this.what;
    }

    public static FeedViewSignal[] values() {
        return (FeedViewSignal[]) $VALUES.clone();
    }

    static {
        FeedViewSignal feedViewSignal = new FeedViewSignal("BEFORE_REFRESH_DATA", 0);
        BEFORE_REFRESH_DATA = feedViewSignal;
        FeedViewSignal feedViewSignal2 = new FeedViewSignal("ON_HANDLE_REFRESH_SUCCESS", 1);
        ON_HANDLE_REFRESH_SUCCESS = feedViewSignal2;
        FeedViewSignal feedViewSignal3 = new FeedViewSignal("ON_FORECAST_REFRESH_VIEW_DRAW_END", 2);
        ON_FORECAST_REFRESH_VIEW_DRAW_END = feedViewSignal3;
        FeedViewSignal feedViewSignal4 = new FeedViewSignal("ON_PATCH_REFRESH_VIEW_DRAW_END", 3);
        ON_PATCH_REFRESH_VIEW_DRAW_END = feedViewSignal4;
        FeedViewSignal feedViewSignal5 = new FeedViewSignal("ON_REFRESH_VIEW_DRAW_END", 4);
        ON_REFRESH_VIEW_DRAW_END = feedViewSignal5;
        FeedViewSignal feedViewSignal6 = new FeedViewSignal("ON_LOAD_MORE_DATA_END", 5);
        ON_LOAD_MORE_DATA_END = feedViewSignal6;
        FeedViewSignal[] feedViewSignalArr = {feedViewSignal, feedViewSignal2, feedViewSignal3, feedViewSignal4, feedViewSignal5, feedViewSignal6};
        $VALUES = feedViewSignalArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedViewSignalArr);
    }

    public final void setWhat(Object obj) {
        this.what = obj;
    }

    public static FeedViewSignal valueOf(String str) {
        return (FeedViewSignal) Enum.valueOf(FeedViewSignal.class, str);
    }

    public FeedViewSignal(String str, int i) {
    }
}
