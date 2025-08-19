package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMsgType[] $VALUES;
    public final int value;
    public static final XrMsgType ACCEPT_COMPENSATE = new XrMsgType("ACCEPT_COMPENSATE", 0, 101);
    public static final XrMsgType NONE = new XrMsgType("NONE", 1, 0);
    public static final XrMsgType CLOCK = new XrMsgType("CLOCK", 2, 1);
    public static final XrMsgType FEED = new XrMsgType("FEED", 3, 2);
    public static final XrMsgType GAME = new XrMsgType("GAME", 4, 3);
    public static final XrMsgType FOLLOW = new XrMsgType("FOLLOW", 5, 4);
    public static final XrMsgType CHANGE = new XrMsgType("CHANGE", 6, 5);
    public static final XrMsgType SYNC = new XrMsgType("SYNC", 7, 6);
    public static final XrMsgType DYNAMIC_RESOLUTION_OPT = new XrMsgType("DYNAMIC_RESOLUTION_OPT", 8, 7);
    public static final XrMsgType MESSAGE = new XrMsgType("MESSAGE", 9, 8);
    public static final XrMsgType ABNORMAL_TERMINAL_SYNC = new XrMsgType("ABNORMAL_TERMINAL_SYNC", 10, 9);
    public static final XrMsgType DEBUG_HELPER = new XrMsgType("DEBUG_HELPER", 11, 1002);
    public static final XrMsgType MIRROR_PREF_EVENT_LOG = new XrMsgType("MIRROR_PREF_EVENT_LOG", 12, 1100);

    public static final /* synthetic */ XrMsgType[] $values() {
        return new XrMsgType[]{ACCEPT_COMPENSATE, NONE, CLOCK, FEED, GAME, FOLLOW, CHANGE, SYNC, DYNAMIC_RESOLUTION_OPT, MESSAGE, ABNORMAL_TERMINAL_SYNC, DEBUG_HELPER, MIRROR_PREF_EVENT_LOG};
    }

    public static EnumEntries<XrMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrMsgType[] values() {
        return (XrMsgType[]) $VALUES.clone();
    }

    static {
        XrMsgType[] xrMsgTypeArr$values = $values();
        $VALUES = xrMsgTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMsgTypeArr$values);
    }

    public static XrMsgType valueOf(String str) {
        return (XrMsgType) Enum.valueOf(XrMsgType.class, str);
    }

    public XrMsgType(String str, int i, int i2) {
        this.value = i2;
    }
}
