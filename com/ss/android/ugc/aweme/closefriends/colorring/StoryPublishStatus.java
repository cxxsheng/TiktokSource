package com.ss.android.ugc.aweme.closefriends.colorring;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StoryPublishStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StoryPublishStatus[] $VALUES;
    public static final StoryPublishStatus CANCEL;
    public static final StoryPublishStatus FAIL;
    public static final StoryPublishStatus START;
    public static final StoryPublishStatus SUCCESS;

    public static EnumEntries<StoryPublishStatus> getEntries() {
        return $ENTRIES;
    }

    public static StoryPublishStatus[] values() {
        return (StoryPublishStatus[]) $VALUES.clone();
    }

    static {
        StoryPublishStatus storyPublishStatus = new StoryPublishStatus("START", 0);
        START = storyPublishStatus;
        StoryPublishStatus storyPublishStatus2 = new StoryPublishStatus("SUCCESS", 1);
        SUCCESS = storyPublishStatus2;
        StoryPublishStatus storyPublishStatus3 = new StoryPublishStatus("FAIL", 2);
        FAIL = storyPublishStatus3;
        StoryPublishStatus storyPublishStatus4 = new StoryPublishStatus("CANCEL", 3);
        CANCEL = storyPublishStatus4;
        StoryPublishStatus[] storyPublishStatusArr = {storyPublishStatus, storyPublishStatus2, storyPublishStatus3, storyPublishStatus4};
        $VALUES = storyPublishStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storyPublishStatusArr);
    }

    public static StoryPublishStatus valueOf(String str) {
        return (StoryPublishStatus) Enum.valueOf(StoryPublishStatus.class, str);
    }

    public StoryPublishStatus(String str, int i) {
    }
}
