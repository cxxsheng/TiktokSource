package com.ss.android.ugc.aweme.xtab.newtab.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class FeedUpInsertLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedUpInsertLocation[] $VALUES;
    public static final FeedUpInsertLocation MY_APPOINT;
    public static final FeedUpInsertLocation OFTEN_WATCH;
    public final String desc;

    public static EnumEntries<FeedUpInsertLocation> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static FeedUpInsertLocation[] values() {
        return (FeedUpInsertLocation[]) $VALUES.clone();
    }

    static {
        FeedUpInsertLocation feedUpInsertLocation = new FeedUpInsertLocation("OFTEN_WATCH", 0, "常看天窗");
        OFTEN_WATCH = feedUpInsertLocation;
        FeedUpInsertLocation feedUpInsertLocation2 = new FeedUpInsertLocation("MY_APPOINT", 1, "我的预约");
        MY_APPOINT = feedUpInsertLocation2;
        FeedUpInsertLocation[] feedUpInsertLocationArr = {feedUpInsertLocation, feedUpInsertLocation2};
        $VALUES = feedUpInsertLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedUpInsertLocationArr);
    }

    public static FeedUpInsertLocation valueOf(String str) {
        return (FeedUpInsertLocation) Enum.valueOf(FeedUpInsertLocation.class, str);
    }

    public FeedUpInsertLocation(String str, int i, String str2) {
        this.desc = str2;
    }
}
