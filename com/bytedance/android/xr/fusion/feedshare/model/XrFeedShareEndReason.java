package com.bytedance.android.xr.fusion.feedshare.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrFeedShareEndReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrFeedShareEndReason[] $VALUES;
    public static final XrFeedShareEndReason ACTIVITY_DESTROY;
    public static final XrFeedShareEndReason END_REASON_CALL_END;
    public static final XrFeedShareEndReason END_REASON_FEED_SHARE_ALL_END;
    public static final XrFeedShareEndReason END_REASON_FEED_SHARE_ALL_END_AND_CALL_END;
    public static final XrFeedShareEndReason END_REASON_FEED_SHARE_END_IN_ROOM_INFO;
    public static final XrFeedShareEndReason END_REASON_SWITCH_TO_GAME;
    public final int value;

    public static EnumEntries<XrFeedShareEndReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrFeedShareEndReason[] values() {
        return (XrFeedShareEndReason[]) $VALUES.clone();
    }

    static {
        XrFeedShareEndReason xrFeedShareEndReason = new XrFeedShareEndReason("END_REASON_CALL_END", 0, 1);
        END_REASON_CALL_END = xrFeedShareEndReason;
        XrFeedShareEndReason xrFeedShareEndReason2 = new XrFeedShareEndReason("END_REASON_FEED_SHARE_ALL_END", 1, 2);
        END_REASON_FEED_SHARE_ALL_END = xrFeedShareEndReason2;
        XrFeedShareEndReason xrFeedShareEndReason3 = new XrFeedShareEndReason("ACTIVITY_DESTROY", 2, 3);
        ACTIVITY_DESTROY = xrFeedShareEndReason3;
        XrFeedShareEndReason xrFeedShareEndReason4 = new XrFeedShareEndReason("END_REASON_FEED_SHARE_ALL_END_AND_CALL_END", 3, 4);
        END_REASON_FEED_SHARE_ALL_END_AND_CALL_END = xrFeedShareEndReason4;
        XrFeedShareEndReason xrFeedShareEndReason5 = new XrFeedShareEndReason("END_REASON_SWITCH_TO_GAME", 4, 5);
        END_REASON_SWITCH_TO_GAME = xrFeedShareEndReason5;
        XrFeedShareEndReason xrFeedShareEndReason6 = new XrFeedShareEndReason("END_REASON_FEED_SHARE_END_IN_ROOM_INFO", 5, 6);
        END_REASON_FEED_SHARE_END_IN_ROOM_INFO = xrFeedShareEndReason6;
        XrFeedShareEndReason[] xrFeedShareEndReasonArr = {xrFeedShareEndReason, xrFeedShareEndReason2, xrFeedShareEndReason3, xrFeedShareEndReason4, xrFeedShareEndReason5, xrFeedShareEndReason6};
        $VALUES = xrFeedShareEndReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrFeedShareEndReasonArr);
    }

    public static XrFeedShareEndReason valueOf(String str) {
        return (XrFeedShareEndReason) Enum.valueOf(XrFeedShareEndReason.class, str);
    }

    public XrFeedShareEndReason(String str, int i, int i2) {
        this.value = i2;
    }
}
