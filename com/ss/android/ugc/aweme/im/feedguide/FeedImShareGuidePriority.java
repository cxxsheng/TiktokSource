package com.ss.android.ugc.aweme.im.feedguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedImShareGuidePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedImShareGuidePriority[] $VALUES;
    public static final FeedImShareGuidePriority HIGH_PRIORITY;
    public static final FeedImShareGuidePriority LOW_PRIORITY;
    public static final FeedImShareGuidePriority MEDIUM_PRIORITY;
    public final int priority;

    public static EnumEntries<FeedImShareGuidePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static FeedImShareGuidePriority[] values() {
        return (FeedImShareGuidePriority[]) $VALUES.clone();
    }

    static {
        FeedImShareGuidePriority feedImShareGuidePriority = new FeedImShareGuidePriority("HIGH_PRIORITY", 0, 10);
        HIGH_PRIORITY = feedImShareGuidePriority;
        FeedImShareGuidePriority feedImShareGuidePriority2 = new FeedImShareGuidePriority("MEDIUM_PRIORITY", 1, 5);
        MEDIUM_PRIORITY = feedImShareGuidePriority2;
        FeedImShareGuidePriority feedImShareGuidePriority3 = new FeedImShareGuidePriority("LOW_PRIORITY", 2, 1);
        LOW_PRIORITY = feedImShareGuidePriority3;
        FeedImShareGuidePriority[] feedImShareGuidePriorityArr = {feedImShareGuidePriority, feedImShareGuidePriority2, feedImShareGuidePriority3};
        $VALUES = feedImShareGuidePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedImShareGuidePriorityArr);
    }

    public static FeedImShareGuidePriority valueOf(String str) {
        return (FeedImShareGuidePriority) Enum.valueOf(FeedImShareGuidePriority.class, str);
    }

    public final int comparePriority(FeedImShareGuidePriority other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.priority - this.priority;
    }

    public final boolean greaterAndEqualThan(FeedImShareGuidePriority other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.priority - other.priority >= 0) {
            return true;
        }
        return false;
    }

    public final boolean greaterThan(FeedImShareGuidePriority other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.priority - other.priority > 0) {
            return true;
        }
        return false;
    }

    public FeedImShareGuidePriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
