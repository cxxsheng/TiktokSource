package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrMsgChannel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMsgChannel[] $VALUES;
    public final int value;
    public static final XrMsgChannel SEI = new XrMsgChannel("SEI", 0, 1);
    public static final XrMsgChannel RTM = new XrMsgChannel("RTM", 1, 2);
    public static final XrMsgChannel SERVER = new XrMsgChannel("SERVER", 2, 3);

    public static final /* synthetic */ XrMsgChannel[] $values() {
        return new XrMsgChannel[]{SEI, RTM, SERVER};
    }

    public static EnumEntries<XrMsgChannel> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static XrMsgChannel[] values() {
        return (XrMsgChannel[]) $VALUES.clone();
    }

    static {
        XrMsgChannel[] xrMsgChannelArr$values = $values();
        $VALUES = xrMsgChannelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMsgChannelArr$values);
    }

    public static XrMsgChannel valueOf(String str) {
        return (XrMsgChannel) Enum.valueOf(XrMsgChannel.class, str);
    }

    public XrMsgChannel(String str, int i, int i2) {
        this.value = i2;
    }
}
