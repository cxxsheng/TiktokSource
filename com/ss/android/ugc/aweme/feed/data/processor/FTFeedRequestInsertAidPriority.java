package com.ss.android.ugc.aweme.feed.data.processor;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FTFeedRequestInsertAidPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FTFeedRequestInsertAidPriority[] $VALUES;
    public static final FTFeedRequestInsertAidPriority INSERT_AID_FOR_LEGO;
    public static final FTFeedRequestInsertAidPriority INSERT_AID_FOR_PUSH;
    public static final FTFeedRequestInsertAidPriority INSERT_AID_FOR_UNREAD_AVATAR;
    public final int priority;

    public static EnumEntries<FTFeedRequestInsertAidPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static FTFeedRequestInsertAidPriority[] values() {
        return (FTFeedRequestInsertAidPriority[]) $VALUES.clone();
    }

    static {
        FTFeedRequestInsertAidPriority fTFeedRequestInsertAidPriority = new FTFeedRequestInsertAidPriority("INSERT_AID_FOR_LEGO", 0, 100);
        INSERT_AID_FOR_LEGO = fTFeedRequestInsertAidPriority;
        FTFeedRequestInsertAidPriority fTFeedRequestInsertAidPriority2 = new FTFeedRequestInsertAidPriority("INSERT_AID_FOR_UNREAD_AVATAR", 1, CameraPositionSearchWaitTime.DEFAULT);
        INSERT_AID_FOR_UNREAD_AVATAR = fTFeedRequestInsertAidPriority2;
        FTFeedRequestInsertAidPriority fTFeedRequestInsertAidPriority3 = new FTFeedRequestInsertAidPriority("INSERT_AID_FOR_PUSH", 2, 300);
        INSERT_AID_FOR_PUSH = fTFeedRequestInsertAidPriority3;
        FTFeedRequestInsertAidPriority[] fTFeedRequestInsertAidPriorityArr = {fTFeedRequestInsertAidPriority, fTFeedRequestInsertAidPriority2, fTFeedRequestInsertAidPriority3};
        $VALUES = fTFeedRequestInsertAidPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fTFeedRequestInsertAidPriorityArr);
    }

    public static FTFeedRequestInsertAidPriority valueOf(String str) {
        return (FTFeedRequestInsertAidPriority) Enum.valueOf(FTFeedRequestInsertAidPriority.class, str);
    }

    public FTFeedRequestInsertAidPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
