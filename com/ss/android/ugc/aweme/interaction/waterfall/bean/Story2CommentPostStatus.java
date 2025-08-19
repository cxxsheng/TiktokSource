package com.ss.android.ugc.aweme.interaction.waterfall.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class Story2CommentPostStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Story2CommentPostStatus[] $VALUES;
    public static final Story2CommentPostStatus STATUS_FAILED;
    public static final Story2CommentPostStatus STATUS_RETRY;
    public static final Story2CommentPostStatus STATUS_START;
    public static final Story2CommentPostStatus STATUS_SUCCESS;
    public final int value;

    public static EnumEntries<Story2CommentPostStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Story2CommentPostStatus[] values() {
        return (Story2CommentPostStatus[]) $VALUES.clone();
    }

    static {
        Story2CommentPostStatus story2CommentPostStatus = new Story2CommentPostStatus("STATUS_START", 0, 0);
        STATUS_START = story2CommentPostStatus;
        Story2CommentPostStatus story2CommentPostStatus2 = new Story2CommentPostStatus("STATUS_SUCCESS", 1, 1);
        STATUS_SUCCESS = story2CommentPostStatus2;
        Story2CommentPostStatus story2CommentPostStatus3 = new Story2CommentPostStatus("STATUS_FAILED", 2, 2);
        STATUS_FAILED = story2CommentPostStatus3;
        Story2CommentPostStatus story2CommentPostStatus4 = new Story2CommentPostStatus("STATUS_RETRY", 3, 3);
        STATUS_RETRY = story2CommentPostStatus4;
        Story2CommentPostStatus[] story2CommentPostStatusArr = {story2CommentPostStatus, story2CommentPostStatus2, story2CommentPostStatus3, story2CommentPostStatus4};
        $VALUES = story2CommentPostStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(story2CommentPostStatusArr);
    }

    public static Story2CommentPostStatus valueOf(String str) {
        return (Story2CommentPostStatus) Enum.valueOf(Story2CommentPostStatus.class, str);
    }

    public Story2CommentPostStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
