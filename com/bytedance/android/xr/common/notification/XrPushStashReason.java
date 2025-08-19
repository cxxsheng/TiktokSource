package com.bytedance.android.xr.common.notification;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XrPushStashReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrPushStashReason[] $VALUES;
    public static final XrPushStashReason BACKGROUND;
    public static final XrPushStashReason CHAT_ROOM;
    public static final XrPushStashReason LIVE;
    public static final XrPushStashReason OTHERS;
    public static final XrPushStashReason OTHER_PUSH;
    public static final XrPushStashReason SPLASH;
    public static final XrPushStashReason VOIP;

    public static EnumEntries<XrPushStashReason> getEntries() {
        return $ENTRIES;
    }

    public static XrPushStashReason[] values() {
        return (XrPushStashReason[]) $VALUES.clone();
    }

    static {
        XrPushStashReason xrPushStashReason = new XrPushStashReason("OTHER_PUSH", 0);
        OTHER_PUSH = xrPushStashReason;
        XrPushStashReason xrPushStashReason2 = new XrPushStashReason("LIVE", 1);
        LIVE = xrPushStashReason2;
        XrPushStashReason xrPushStashReason3 = new XrPushStashReason("VOIP", 2);
        VOIP = xrPushStashReason3;
        XrPushStashReason xrPushStashReason4 = new XrPushStashReason("CHAT_ROOM", 3);
        CHAT_ROOM = xrPushStashReason4;
        XrPushStashReason xrPushStashReason5 = new XrPushStashReason("SPLASH", 4);
        SPLASH = xrPushStashReason5;
        XrPushStashReason xrPushStashReason6 = new XrPushStashReason("BACKGROUND", 5);
        BACKGROUND = xrPushStashReason6;
        XrPushStashReason xrPushStashReason7 = new XrPushStashReason("OTHERS", 6);
        OTHERS = xrPushStashReason7;
        XrPushStashReason[] xrPushStashReasonArr = {xrPushStashReason, xrPushStashReason2, xrPushStashReason3, xrPushStashReason4, xrPushStashReason5, xrPushStashReason6, xrPushStashReason7};
        $VALUES = xrPushStashReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrPushStashReasonArr);
    }

    public static XrPushStashReason valueOf(String str) {
        return (XrPushStashReason) Enum.valueOf(XrPushStashReason.class, str);
    }

    public XrPushStashReason(String str, int i) {
    }
}
