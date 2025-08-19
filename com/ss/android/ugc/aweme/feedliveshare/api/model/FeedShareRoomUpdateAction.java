package com.ss.android.ugc.aweme.feedliveshare.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedShareRoomUpdateAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedShareRoomUpdateAction[] $VALUES;
    public static final FeedShareRoomUpdateAction JOIN_ROOM;
    public static final FeedShareRoomUpdateAction LEAVE_ROOM;
    public static final FeedShareRoomUpdateAction NOT_USED;
    public static final FeedShareRoomUpdateAction SWITCH_ON_THE_CALL;
    public final int value;

    public static EnumEntries<FeedShareRoomUpdateAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FeedShareRoomUpdateAction[] values() {
        return (FeedShareRoomUpdateAction[]) $VALUES.clone();
    }

    static {
        FeedShareRoomUpdateAction feedShareRoomUpdateAction = new FeedShareRoomUpdateAction("NOT_USED", 0, 0);
        NOT_USED = feedShareRoomUpdateAction;
        FeedShareRoomUpdateAction feedShareRoomUpdateAction2 = new FeedShareRoomUpdateAction("JOIN_ROOM", 1, 1);
        JOIN_ROOM = feedShareRoomUpdateAction2;
        FeedShareRoomUpdateAction feedShareRoomUpdateAction3 = new FeedShareRoomUpdateAction("LEAVE_ROOM", 2, 2);
        LEAVE_ROOM = feedShareRoomUpdateAction3;
        FeedShareRoomUpdateAction feedShareRoomUpdateAction4 = new FeedShareRoomUpdateAction("SWITCH_ON_THE_CALL", 3, 3);
        SWITCH_ON_THE_CALL = feedShareRoomUpdateAction4;
        FeedShareRoomUpdateAction[] feedShareRoomUpdateActionArr = {feedShareRoomUpdateAction, feedShareRoomUpdateAction2, feedShareRoomUpdateAction3, feedShareRoomUpdateAction4};
        $VALUES = feedShareRoomUpdateActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedShareRoomUpdateActionArr);
    }

    public static FeedShareRoomUpdateAction valueOf(String str) {
        return (FeedShareRoomUpdateAction) Enum.valueOf(FeedShareRoomUpdateAction.class, str);
    }

    public FeedShareRoomUpdateAction(String str, int i, int i2) {
        this.value = i2;
    }
}
