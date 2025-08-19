package com.bytedance.android.livesdk.revenue.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class LogCommon {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogCommon[] $VALUES;
    public static final LogCommon DRAWER_LOG;
    public static final LogCommon FOLLOW_LOG;
    public static final LogCommon GAME_PARAM_ITEM;
    public static final LogCommon LINKMIC_SCENE_DATA;
    public static final LogCommon LIVE_AD_LOG;
    public static final LogCommon LIVE_END_PAGE_LOG;
    public static final LogCommon LIVE_SEARCH_LOG;
    public static final LogCommon LIVE_SHARE_LOG;
    public static final LogCommon PAD_DATA_LOG;
    public static final LogCommon PAGE_SOURCE_LOG;
    public static final LogCommon RECOMMEND_SOURCE_LOG;
    public static final LogCommon REMOVE_STAGING_FLAG_LOG;
    public static final LogCommon ROOM;

    public static EnumEntries<LogCommon> getEntries() {
        return $ENTRIES;
    }

    public static LogCommon[] values() {
        return (LogCommon[]) $VALUES.clone();
    }

    static {
        LogCommon logCommon = new LogCommon("ROOM", 0);
        ROOM = logCommon;
        LogCommon logCommon2 = new LogCommon("LIVE_SHARE_LOG", 1);
        LIVE_SHARE_LOG = logCommon2;
        LogCommon logCommon3 = new LogCommon("PAGE_SOURCE_LOG", 2);
        PAGE_SOURCE_LOG = logCommon3;
        LogCommon logCommon4 = new LogCommon("FOLLOW_LOG", 3);
        FOLLOW_LOG = logCommon4;
        LogCommon logCommon5 = new LogCommon("RECOMMEND_SOURCE_LOG", 4);
        RECOMMEND_SOURCE_LOG = logCommon5;
        LogCommon logCommon6 = new LogCommon("LIVE_END_PAGE_LOG", 5);
        LIVE_END_PAGE_LOG = logCommon6;
        LogCommon logCommon7 = new LogCommon("DRAWER_LOG", 6);
        DRAWER_LOG = logCommon7;
        LogCommon logCommon8 = new LogCommon("LIVE_AD_LOG", 7);
        LIVE_AD_LOG = logCommon8;
        LogCommon logCommon9 = new LogCommon("GAME_PARAM_ITEM", 8);
        GAME_PARAM_ITEM = logCommon9;
        LogCommon logCommon10 = new LogCommon("LIVE_SEARCH_LOG", 9);
        LIVE_SEARCH_LOG = logCommon10;
        LogCommon logCommon11 = new LogCommon("LINKMIC_SCENE_DATA", 10);
        LINKMIC_SCENE_DATA = logCommon11;
        LogCommon logCommon12 = new LogCommon("REMOVE_STAGING_FLAG_LOG", 11);
        REMOVE_STAGING_FLAG_LOG = logCommon12;
        LogCommon logCommon13 = new LogCommon("PAD_DATA_LOG", 12);
        PAD_DATA_LOG = logCommon13;
        LogCommon[] logCommonArr = {logCommon, logCommon2, logCommon3, logCommon4, logCommon5, logCommon6, logCommon7, logCommon8, logCommon9, logCommon10, logCommon11, logCommon12, logCommon13};
        $VALUES = logCommonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logCommonArr);
    }

    public static LogCommon valueOf(String str) {
        return (LogCommon) Enum.valueOf(LogCommon.class, str);
    }

    public LogCommon(String str, int i) {
    }
}
