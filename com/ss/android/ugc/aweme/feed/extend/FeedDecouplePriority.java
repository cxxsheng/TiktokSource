package com.ss.android.ugc.aweme.feed.extend;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedDecouplePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedDecouplePriority[] $VALUES;
    public static final FeedDecouplePriority HIGH;
    public static final FeedDecouplePriority LOW;
    public static final FeedDecouplePriority MID;
    public static final FeedDecouplePriority MID_HIGH;
    public static final FeedDecouplePriority MID_LOW;
    public final int value;

    public static EnumEntries<FeedDecouplePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FeedDecouplePriority[] values() {
        return (FeedDecouplePriority[]) $VALUES.clone();
    }

    static {
        FeedDecouplePriority feedDecouplePriority = new FeedDecouplePriority("LOW", 0, 1);
        LOW = feedDecouplePriority;
        FeedDecouplePriority feedDecouplePriority2 = new FeedDecouplePriority("MID_LOW", 1, 100);
        MID_LOW = feedDecouplePriority2;
        FeedDecouplePriority feedDecouplePriority3 = new FeedDecouplePriority("MID", 2, CameraPositionSearchWaitTime.DEFAULT);
        MID = feedDecouplePriority3;
        FeedDecouplePriority feedDecouplePriority4 = new FeedDecouplePriority("MID_HIGH", 3, LivePhotoEditExperiments.DEFAULT);
        MID_HIGH = feedDecouplePriority4;
        FeedDecouplePriority feedDecouplePriority5 = new FeedDecouplePriority("HIGH", 4, 1000);
        HIGH = feedDecouplePriority5;
        FeedDecouplePriority[] feedDecouplePriorityArr = {feedDecouplePriority, feedDecouplePriority2, feedDecouplePriority3, feedDecouplePriority4, feedDecouplePriority5};
        $VALUES = feedDecouplePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedDecouplePriorityArr);
    }

    public static FeedDecouplePriority valueOf(String str) {
        return (FeedDecouplePriority) Enum.valueOf(FeedDecouplePriority.class, str);
    }

    public FeedDecouplePriority(String str, int i, int i2) {
        this.value = i2;
    }
}
